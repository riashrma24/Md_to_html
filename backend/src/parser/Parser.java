package parser;

import lexer.*;
import parser.ast.*;

import java.util.ArrayList;
import java.util.List;

public class Parser {

    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public List<Node> parse() {
        List<Node> nodes = new ArrayList<>();

        while (!match(TokenType.EOF)) {

            int headingLevel = 0;
            if (match(TokenType.DOUBLE_HASH)) {
                consume();
                headingLevel = 2;
            } else if (match(TokenType.HASH)) {
                consume();
                headingLevel = 1;
            }

            List<Node> inline = parseInline();

            if (headingLevel > 0) {
                nodes.add(new HeadingNode(headingLevel, inline));
            } else {
                nodes.add(new ParagraphNode(inline));
            }

            if (match(TokenType.NEWLINE)) consume();
        }

        return nodes;
    }

    private List<Node> parseInline() {
        List<Node> nodes = new ArrayList<>();

        while (!match(TokenType.NEWLINE) && !match(TokenType.EOF)) {

            if (match(TokenType.DOUBLE_STAR)) {
                consume();
                Node inner = new TextNode(consume().value);
                consumeExpected(TokenType.DOUBLE_STAR);
                nodes.add(new StrongNode(inner));
            }
            else if (match(TokenType.STAR)) {
                consume();
                Node inner = new TextNode(consume().value);
                consumeExpected(TokenType.STAR);
                nodes.add(new EmphasisNode(inner));
            }
            else {
                nodes.add(new TextNode(consume().value));
            }
        }

        return nodes;
    }

    private boolean match(TokenType type) {
        return tokens.get(pos).type == type;
    }

    private Token consume() {
        return tokens.get(pos++);
    }

    private void consumeExpected(TokenType type) {
        if (!match(type)) {
            throw new RuntimeException("Expected " + type);
        }
        consume();
    }
}


package lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (c == '\n') {
                tokens.add(new Token(TokenType.NEWLINE, "\n"));
                pos++;
            }
            else if (c == '#' && peek() == '#') {
                tokens.add(new Token(TokenType.DOUBLE_HASH, "##"));
                pos += 2;
            }
            else if (c == '#') {
                tokens.add(new Token(TokenType.HASH, "#"));
                pos++;
            }
            else if (c == '*' && peek() == '*') {
                tokens.add(new Token(TokenType.DOUBLE_STAR, "**"));
                pos += 2;
            }
            else if (c == '*') {
                tokens.add(new Token(TokenType.STAR, "*"));
                pos++;
            }
            else {
                StringBuilder text = new StringBuilder();
                while (pos < input.length()
                        && "#*\n".indexOf(input.charAt(pos)) == -1) {
                    text.append(input.charAt(pos));
                    pos++;
                }
                tokens.add(new Token(TokenType.TEXT, text.toString()));
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
    }

    private char peek() {
        return (pos + 1 < input.length()) ? input.charAt(pos + 1) : '\0';
    }
}


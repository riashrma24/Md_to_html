package parser.ast;

public class TextNode implements Node {
    private final String text;

    public TextNode(String text) {
        this.text = text;
    }

    @Override
    public String toHtml() {
        return text;
    }
}


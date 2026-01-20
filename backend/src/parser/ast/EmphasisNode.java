package parser.ast;

public class EmphasisNode implements Node {
    private final Node child;

    public EmphasisNode(Node child) {
        this.child = child;
    }

    @Override
    public String toHtml() {
        return "<em>" + child.toHtml() + "</em>";
    }
}


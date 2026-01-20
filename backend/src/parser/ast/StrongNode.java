package parser.ast;

public class StrongNode implements Node {
    private final Node child;

    public StrongNode(Node child) {
        this.child = child;
    }

    @Override
    public String toHtml() {
        return "<strong>" + child.toHtml() + "</strong>";
    }
}


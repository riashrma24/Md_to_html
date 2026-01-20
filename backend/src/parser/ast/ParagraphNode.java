package parser.ast;

import java.util.List;

public class ParagraphNode implements Node {
    private final List<Node> children;

    public ParagraphNode(List<Node> children) {
        this.children = children;
    }

    @Override
    public String toHtml() {
        StringBuilder sb = new StringBuilder("<p>");
        for (Node n : children) sb.append(n.toHtml());
        sb.append("</p>");
        return sb.toString();
    }
}


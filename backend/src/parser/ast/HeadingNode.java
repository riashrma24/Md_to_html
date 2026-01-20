package parser.ast;

import java.util.List;

public class HeadingNode implements Node {
    private final int level;
    private final List<Node> children;

    public HeadingNode(int level, List<Node> children) {
        this.level = level;
        this.children = children;
    }

    @Override
    public String toHtml() {
        StringBuilder sb = new StringBuilder("<h" + level + ">");
        for (Node n : children) sb.append(n.toHtml());
        sb.append("</h" + level + ">");
        return sb.toString();
    }
}


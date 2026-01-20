package renderer;

import parser.ast.Node;
import java.util.List;

public class HtmlRenderer {

    public String render(List<Node> nodes) {
        StringBuilder html = new StringBuilder();
        for (Node node : nodes) {
            html.append(node.toHtml()).append("\n");
        }
        return html.toString();
    }
}


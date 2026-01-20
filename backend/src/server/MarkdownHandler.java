package server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import lexer.Lexer;
import lexer.Token;
import parser.Parser;
import parser.ast.Node;
import renderer.HtmlRenderer;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MarkdownHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) {
        try {
           
		exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
		exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
		exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");

		// Preflight OPTIONS request
		if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
		    exchange.sendResponseHeaders(204, -1); // No content
		    return;
		}

		System.out.println("Request received"); // <-- this should now print
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                exchange.sendResponseHeaders(405, -1);
                return;
            }

            String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
            );

	    String markdown = body
	    .replaceAll(".*\"markdown\"\\s*:\\s*\"", "")
	    .replaceAll("\"\\s*}", "");

	     markdown = markdown.replace("\\n", "\n");
	     
	    markdown = markdown
		.replaceAll("\\\\n", "\n") 
		.replaceAll("\\\\t", "\t")   
		.replaceAll("\\\\\"", "\""); 
		
            Lexer lexer = new Lexer(markdown);
            List<Token> tokens = lexer.tokenize();

            Parser parser = new Parser(tokens);
            List<Node> ast = parser.parse();

            HtmlRenderer renderer = new HtmlRenderer();
            String html = renderer.render(ast);

            exchange.getResponseHeaders().add("Content-Type", "text/html");
       
            
       	    
	    if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
	    	exchange.sendResponseHeaders(204, -1);
	    	return;
	    }

       	    
     	    exchange.sendResponseHeaders(200, html.getBytes().length);


            OutputStream os = exchange.getResponseBody();
            os.write(html.getBytes());
            os.close();

        } catch (Exception e) {
            e.printStackTrace();
            try {
                exchange.sendResponseHeaders(500, -1);
            } catch (Exception ignored) {}
        }
    }
}


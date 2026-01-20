import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

import server.MarkdownHandler;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8082), 0);
        server.createContext("/convert", new MarkdownHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Server running on http://localhost:8082");
    }
}

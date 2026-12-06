import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;
public class Server {
    public static void main(String[] args) throws IOException {
// Start a Java server on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

// Route for main HTML page
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                byte[] htmlBytes = Files.readAllBytes(Paths.get("index.html"));
                exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, htmlBytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(htmlBytes);
                os.close();
            }
        });
// Route for CSS stylesheet
        server.createContext("/style.css", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                byte[] cssBytes = Files.readAllBytes(Paths.get("style.css"));
                exchange.getResponseHeaders().set("Content-Type", "text/css; charset=UTF-8");
                exchange.sendResponseHeaders(200, cssBytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(cssBytes);
                os.close();
            }
        });
        server.setExecutor(null);
        server.start();
        System.out.println("Java server running at http://localhost:8080");
    }
}
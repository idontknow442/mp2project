import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
public class Server {
public static void main(String[] args) throws IOException {
// 1. Create a web server on port 8080 (your computer)
HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
// 2. When someone visits the main page ("/"), send index.html
server.createContext("/", exchange -> {
byte[] html = Files.readAllBytes(Path.of("index.html"));
exchange.getResponseHeaders().set("Content-Type", "text/html");
exchange.sendResponseHeaders(200, html.length);
OutputStream out = exchange.getResponseBody();
out.write(html);
out.close();
});
// 3. When the browser asks for style.css, send style.css
server.createContext("/style.css", exchange -> {
byte[] css = Files.readAllBytes(Path.of("style.css"));
exchange.getResponseHeaders().set("Content-Type", "text/css");
exchange.sendResponseHeaders(200, css.length);
OutputStream out = exchange.getResponseBody();
out.write(css);
out.close();
});
// 4. Start the server
server.start();
System.out.println("Open http://localhost:8080 in your browser!");
}
}
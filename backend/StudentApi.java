import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentApi {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api/test", (httpExchange) -> {
            String response = "java backed is working!";
            httpExchange.sendResponseHeaders(200, response.getBytes().length);
            httpExchange.getResponseBody().write(response.getBytes());
            httpExchange.close();
        });
        server.start();
        System.out.println("server started at http://localhost:8080");
    }

    private static Connection getConnection() throws SQLException{
        String url = "jdbc:sqlite:C:/Users/prane/college.db";
        Connection con = DriverManager.getConnection(url);
        System.out.println("database connected successfully");
        return con;
    }
}
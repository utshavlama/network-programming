import java.net.URL;

public class URLExample {
    public static void main(String[] args) {
        try {
            URL url1 = new URL("https://www.w3schools.com/java/default.asp");
            System.out.println("Protocol: " + url1.getProtocol());
            System.out.println("Host: " + url1.getHost());
            System.out.println("Port: " + url1.getPort());
            System.out.println("File: " + url1.getFile());
            System.out.println("Query: " + url1.getQuery());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

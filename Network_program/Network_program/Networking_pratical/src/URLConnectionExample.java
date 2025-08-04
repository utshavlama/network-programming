import java.net.*;


public class URLConnectionExample {
    public static void main(String[] args) {
        try {
            // Create URL object
            URL url = new URL("https://tufohss.edu.np");

            // Open connection
            URLConnection connection = url.openConnection();

            // Print the URL of the connection
            System.out.println("Connected URL: " + connection.getURL());

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

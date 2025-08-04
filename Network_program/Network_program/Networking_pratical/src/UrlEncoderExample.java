import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;

public class UrlEncoderExample {
    public static void main(String[] args) throws MalformedURLException, UnsupportedEncodingException {
        // TODO Auto-generated method stub

        // String to be encoded as requested by the user
        String baseUrl = "https://www.javatpoint.com/";
        String query = "e java T point";
        System.out.println("URL without any encoding : ");

        // Creating an object of the URL class
        URL url = new URL(baseUrl + query);
        System.out.println(url);

        // Using the encode() method to encode the URL
        System.out.println("URL after encoding : ");
        url = new URL(baseUrl + URLEncoder.encode(query, "UTF-8"));
        System.out.println(url);
    }
}

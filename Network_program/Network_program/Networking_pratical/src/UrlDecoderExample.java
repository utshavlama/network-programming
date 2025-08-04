import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class UrlDecoderExample {
    public static void main(String[] args) throws UnsupportedEncodingException {
        // Encoded string
        String encodedString = "u%40geeks%2bfor%2bgeeks";
        System.out.println("Encoded String : " + encodedString);

        // decode() method
        System.out.println("Decoded String : " + URLDecoder.decode(encodedString, "UTF-8"));
    }
}

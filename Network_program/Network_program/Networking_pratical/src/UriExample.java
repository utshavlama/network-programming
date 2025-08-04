import java.net.URI;
import java.net.URISyntaxException;

public class UriExample {
    public static void main(String[] args) throws URISyntaxException {
        // TODO Auto-generated method stub
        URI uri1 = new URI("http://www.google.com");
        URI uri2 = new URI("URN:ISBN:0-395-36341-1");

        System.out.println(uri1);
        System.out.println("Authority: " + uri1.getAuthority());
        System.out.println("Fragment: " + uri1.getFragment());
        System.out.println("Host: " + uri1.getHost());
        System.out.println("Scheme: " + uri1.getScheme());
        System.out.println("Port: " + uri1.getPort());

        System.out.println(".............");

        System.out.println("Authority: " + uri2.getAuthority());
        System.out.println("Fragment: " + uri2.getFragment());
        System.out.println("Host: " + uri2.getHost());
        System.out.println("Scheme: " + uri2.getScheme());
        System.out.println("Port: " + uri2.getPort());
    }
}

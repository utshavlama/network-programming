import java.net.URI;

public class RelativeUsingRelativize {
    public static void main(String[] args) throws Exception {
        // TODO Auto-generated method stub
        URI absolute = new URI("https://www.w3schools.com/css/default.asp");
        URI top = new URI("https://www.w3schools.com");
        URI resolved = top.relativize(absolute);
        System.out.println(resolved);
    }
}

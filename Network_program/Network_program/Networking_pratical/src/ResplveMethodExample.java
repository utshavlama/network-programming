import java.net.URI;

public class ResplveMethodExample {
    public static void main(String[] args) throws Exception{
        URI absolute = new URI("https://www.w3schools.com/");
        URI relative = new URI("css/default.asp");
        URI resolved = absolute.resolve(relative);
        System.out.println(resolved);
    }
}

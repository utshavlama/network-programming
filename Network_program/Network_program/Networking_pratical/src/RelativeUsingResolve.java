import java.net.URI;

public class  RelativeUsingResolve {
    public static void main(String[] args) throws Exception {
        // TODO Auto-generated method stub
        //URI absolute = new URI("http://www.example.com/images/logo.png");
        URI top = new URI("java/books/");
        URI resolved = top.resolve("ja2/examples/08/index.html");
        System.out.println(resolved);
    }

}

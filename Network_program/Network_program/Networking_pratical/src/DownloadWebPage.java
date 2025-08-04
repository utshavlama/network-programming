import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class DownloadWebPage {
    public static void main(String[] args) {
        try {
            // TODO Auto-generated method stub
            URL url = new URL("https://www.w3schools.com/html/html_intro.asp");

            URLConnection urlcon = url.openConnection(); // connection to website
            // URL information read
            InputStream stream = urlcon.getInputStream(); // data read from URL
            // website first character to last, all data will be displayed.
            int i;
            while ((i = stream.read()) != -1) {
                System.out.print((char) i);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

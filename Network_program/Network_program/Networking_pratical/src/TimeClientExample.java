import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Date;

public class TimeClientExample {
    public static void main(String[] args) {
        try{
            Socket s = new Socket("time.nist.gov",13);
            InputStream in = s.getInputStream();
            InputStreamReader isr = new InputStreamReader(in,"ASCII");
            BufferedReader br = new BufferedReader(isr);
            br.lines().forEach(System.out::println);
            System.out.println(new Date().toString());
        }catch (Exception e){
            System.out.println(e);
        }

    }
}

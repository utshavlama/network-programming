import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class ReadServerSocket {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("localhost",2345);
        InputStream in =s.getInputStream();
        InputStreamReader isr= new InputStreamReader(in,"ASCII");
        BufferedReader br = new BufferedReader(isr);
        br.lines().forEach(System.out::println);
    }
}

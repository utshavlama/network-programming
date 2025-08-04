import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;

import static java.lang.System.out;

public class WriteServerSocket {
    public static void main(String[] args) {
        try{
            ServerSocket ss = new ServerSocket(2345);
            Socket s =ss.accept();
            Writer out = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
            out.write("hello there!\r\n");
            out.write("Goodbye now\r\n");
            out.flush();
            s.close();
        }catch(Exception e){
            System.err.println(e);
        }
    }
}

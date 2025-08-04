import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocketFactory;
import java.net.ServerSocket;
import java.net.Socket;

public class SecureServer {
    public static void main(String[] args) {
        try{
            SSLServerSocketFactory factory =(SSLServerSocketFactory)SSLServerSocketFactory.getDefault();
            ServerSocket serverSocket = factory.createServerSocket(1078);
            Socket s =serverSocket.accept();
            System.out.println(s+"Client accepted and connected....");
            s.close();

        }catch (Exception e){
            System.out.println(e);
        }
    }
}

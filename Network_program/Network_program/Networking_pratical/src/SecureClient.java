import javax.net.ssl.SSLSocketFactory;
import java.net.Socket;

public class SecureClient {
    public static void main(String[] args) {
        try{
            SSLSocketFactory factory =(SSLSocketFactory) SSLSocketFactory.getDefault();
            Socket socket = factory.createSocket("localhost",1078);
            System.out.println("server connected:"+socket);
            socket.close();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}

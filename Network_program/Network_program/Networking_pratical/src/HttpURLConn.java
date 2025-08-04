import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

// DUE IN PAPER
public class HttpURLConn {
    public static void main(String[] args){
        try{
            URL url1 = new URL("https://www.youtube.com/watch?v=pFgDEMdnRFA");
            HttpURLConnection urlcon =(HttpURLConnection)url1.openConnection();
            InputStream stream = urlcon.getInputStream();
            for(int i =1;i<=8;i++){
                System.out.println(urlcon.getHeaderFieldKey(i)+"="+urlcon.getHeaderField(i));

            }
            urlcon.disconnect();
        }catch (Exception e){
            System.out.println(e);
        }
    }

}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import static org.jcp.xml.dsig.internal.dom.DOMKeyInfo.getContent;

public class HttpResponseCode {
    public static void main(String[] args) throws IOException {
//        String url ="https://www.tpointtech.com/control-statements-in-java";
        String url ="https://www.tpointtech.com/java-tutorial";
        HttpURLConnection httpUrlConnection = getURLConnection(url);
        InputStream inputStream = getContent(httpUrlConnection);
        printInputStream(inputStream);


    }
    private static HttpURLConnection getURLConnection(String urlToConnect) throws IOException{
        URL url = new URL(urlToConnect);
        HttpURLConnection httpUrlConnection =(HttpURLConnection) url.openConnection();
        return httpUrlConnection;
    }

    private static InputStream getContent(HttpURLConnection httpUrlConnection) throws IOException{
        int responseCode=httpUrlConnection.getResponseCode();
        InputStream inputStream;
        if (responseCode>=200 && responseCode<400){
            inputStream = httpUrlConnection.getInputStream();
        }else{
            inputStream=httpUrlConnection.getErrorStream();

        }
        return inputStream;
    }
    private static void printInputStream(InputStream inputStream) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
        String lines;
        while ((lines =br.readLine())!=null){
            System.out.println(lines);
        }
        br.close();
    }

}

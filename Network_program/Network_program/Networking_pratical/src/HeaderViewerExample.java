import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class HeaderViewerExample {
    public static void main(String[] args) throws Exception {
        String resource ="https://www.w3schools.com/";

        URL url = new URL(resource);
        URLConnection conn = url.openConnection();
        String contentType = conn.getContentType();
        System.out.println("ContentType: "+contentType);

        int conLengthint =conn.getContentLength();
        System.out.println("ContentLengthint:"+conLengthint);

         long contentLengthLong = conn.getContentLengthLong();
        System.out.println("ContentLengthLong "+contentLengthLong);

        String contentEncoding = conn.getContentEncoding();
        System.out.println("contentEncoding:"+contentEncoding);

        long dateinMills=conn.getDate();
        Date documentSent =new Date(dateinMills);
        System.out.println("DocumentSent"+documentSent);

        long expirationMills = conn.getExpiration();
        Date expireDate= new Date(expirationMills);

        System.out.println("ExpireDate "+expireDate);

        long lastModifiedMills = conn.getLastModified();
        Date lastModifiedDate = new Date(lastModifiedMills);
        System.out.println("LastModifiedDate"+lastModifiedDate);


    }
}

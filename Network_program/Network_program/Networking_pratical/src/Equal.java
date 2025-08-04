import java.net.URL;

public class Equal{
    public static void main(String[] args) {
        try{
            URL www = new URL("http://www.ibiblio.org");
            URL ibiblio = new URL("http://www.ibiblio.org");
            if(ibiblio.equals(www)){
                System.out.println(ibiblio+"is the same as "+www);

            }else {
                System.out.println(ibiblio+"isnot same as "+www);
            }
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
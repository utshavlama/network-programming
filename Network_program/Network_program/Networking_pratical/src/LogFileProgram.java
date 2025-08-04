import java.sql.SQLOutput;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogFileProgram {
   private static  Logger log = Logger.getLogger("request");

    public static void main(String[] args) {
        try{
            log.info("Line Number:"+new Exception().getStackTrace()[0].getLineNumber());
            System.out.println("hii............");
            log.info("line no throw:"+new Throwable().getStackTrace()[0].getLineNumber());

        }catch (RuntimeException e){
            log.log(Level.SEVERE,"error"+e.getMessage());
        }
    }
}

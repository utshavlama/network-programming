import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.List;

public class CookiesManagerExample {
    public static void main(String[] args) {
        CookieManager cookieManager = new CookieManager();
        CookieStore cookieStore= cookieManager.getCookieStore();

        //creating cookie and URi
        HttpCookie cookieA = new HttpCookie("c1","ram");
        HttpCookie cookieB = new HttpCookie("c2","sita");
        HttpCookie cookieC = new HttpCookie("c3","hari");

        URI uri1 = URI.create("https://test1.com/");
        URI uri2 = URI.create("https://test2.com/");

        cookieStore.add(uri1,cookieA);
        cookieStore.add(uri2,cookieB);
        cookieStore.add(null,cookieC);

        List cookieList=cookieStore.getCookies();
        System.out.println("Cookies list CookieStore:"+cookieList);

        cookieStore.remove(uri1,cookieA);
        List<HttpCookie> remainingCookieList = cookieStore.getCookies();
         cookieStore.removeAll();

         List EmptyCookieList =cookieStore.getCookies();
        System.out.println("Empty CookieStore:"+cookieList);



    }
}

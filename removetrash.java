import java.util.*;

public class removetrash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String newstr = str.replaceAll("[^a-zA-Z ]","");

        System.out.println(newstr);
    }
    
}

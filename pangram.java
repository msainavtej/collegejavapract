import java.util.*;

public class pangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] ch = new char[str.length()];
        int i = 0;
        for(String s : str.split("")){
            if(!s.equals(" ")){
                ch[i] = s.charAt(0);
                i++;
            }
            else{
                continue;
            }
        }

        int[] alpha = new int[26];
        for(int m = 0; m < 26; m++){
            alpha[m] = 0;
        }
        char a = 'a';
        for(int k = 0; k < 26; k++){
            for(int j = 0; j < str.length(); j++){
                if(ch[j] == a){
                    alpha[k]++;
                }
            }
            a = (char) ((int)a + 1);
        }
        int count = 0;
        for(int z = 0; z < 26; z++){
            if(alpha[z] == 0){
                break;
            }
            else{
                count++;
            }
        }

        if(count == 26){
            System.out.println("Pangram");
        }
        else{
            System.out.println("Not a pangram");
        }
    }
}

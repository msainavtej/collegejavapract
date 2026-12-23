// Prime numbers program but not working

import java.util.*;

public class primenum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b;
        a = sc.nextInt();
        b = sc.nextInt();
        int num;
        int count = 0;
        int[] prime = new int[b - a];
        int x = 0;
        for(int i = a; i <=b; i++){
            num = i - 1;
            while(num>1){
                if(i % num != 0){
                    count++;
                }
                else{
                    break;
                }
                num--;
            }

            if(count == i){
                prime[x] = i;
                x++;
            }
        }

        for(int z = 0; z < prime.length; z++){
            System.out.println(prime[z]);
        }
    }
}


class checkprime{
    int check(int n){
        int num = n - 1;
        int count = 0;
        while(num > 1){
            if(n % num != 0){
                count++;
            }
        }

        if(count == num - 1){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not prime");
        }
    }
}

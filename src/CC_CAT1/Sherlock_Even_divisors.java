package CC_CAT1;

import java.util.*;
public class Sherlock_Even_divisors{
    public static int even_div(int num){
        int count=0;
        if(num%2!=0){
            return 0;
        }
        for(int i=2;i<=num;i++){
            if(num%i==0 && i%2==0){
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(even_div(n));
    }
}
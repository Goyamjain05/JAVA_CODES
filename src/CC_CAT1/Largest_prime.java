package CC_CAT1;
import java.util.*;

public class Largest_prime{
    public static int function(int n , int p){
        int result=0;
        while(n>0){
            n=n/p;
            result=result+n;
        }


        return result;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int p=sc.nextInt();
        System.out.print(function(n,p));
    }
}
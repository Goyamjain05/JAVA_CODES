package CC_CAT1;
import java.util.*;

public class Find_Nth_digit{
    public static int nthdigit(int n){
        int digit_len=1;
        long count=9;
        int start=1;
        while(n>digit_len*count){
            n-=digit_len*count;
            digit_len++;
            count*=10;
            start*=10;
        }
        int number=start+(n-1)/digit_len;
        String s=String.valueOf(number);
        return s.charAt((n-1)%digit_len) -'0';
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(nthdigit(n));
    }
}
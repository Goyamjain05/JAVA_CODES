package CC_CAT1;
import java.util.*;

public class Sieve{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //int answer;
        for(int i=2;i<=n;i++){
            int count=0;
            for(int j=2;j<=n;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==1){
                System.out.print(i+" ");
            }
        }
    }
}
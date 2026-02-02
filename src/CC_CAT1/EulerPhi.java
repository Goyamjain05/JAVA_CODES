package CC_CAT1;
import java.util.*;
public class EulerPhi{
    public static int EulerPhi(int n){
        int result=n;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                while(n%i==0){
                    n=n/i;
                }
            }
            result=result-result/i; ///result-=result/i
        }
        if(n>1){
            result=result-result/n;
        }
        return result;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(EulerPhi(n));
    }
}
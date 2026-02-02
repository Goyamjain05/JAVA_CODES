//package CC_CAT1;
//import java.util.*;
//
//public class Chineese_rem{
//    public static int chineese(int num[],int rem[], int n){
//        int x=1;
//        while(true){
//            int j;
//            for(j=0;j<n;j++){
//                if(x%num[j]!=rem[j]){
//                    break;
//                }
//            }
//            if(j==n){
//                return x;
//            }
//            x++;
//        }
//    }
//    public static void main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        int[] num=new int[n];
//        int[] rem=new int[n];
//        for(int i=0;i<n;i++){
//            num[i]=sc.nextInt();
//        }
//        for(int i=0;i<n;i++){
//            rem[i]=sc.nextInt();
//        }
//        System.out.print(chineese(num,rem,n));
//    }
//}

package CC_CAT1;
import java.util.*;

public class Chineese_rem{
    public static int function(int n,int num[] , int rem[]){
        int x=1;
        while(true){
            int j;
            for(j=0;j<n;j++){
                if(x%num[j]!=rem[j]){
                    break;
                }
            }
            if(j==n){
                return x;
            }
            x++;
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] num=new int[n];
        int[] rem=new int[n];
        for(int i=0;i<n;i++){
            num[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            rem[i]=sc.nextInt();
        }
        System.out.print(function(n,num,rem));
    }
}

package CC_CAT1;
import java.util.*;

public class AliceApple{
    public static int alice_apple(int M, int K , int S , int N ,int E , int W){
        if(M<=K*S){
            return M;
        }
        else if(M<=K*S + E + W){
            return S*K + (M-S*K);
        }
        else {
            return -1;
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //String s=String.valueOf(num);

        //Number of red apple
        int M=sc.nextInt();

        //Red apples in each tree
        int K=sc.nextInt();

        //Trees in each direction
        int S=sc.nextInt();
        int N=sc.nextInt();
        int E=sc.nextInt();
        int W=sc.nextInt();

        System.out.print(alice_apple(M,K,S,N,E,W));

    }
}
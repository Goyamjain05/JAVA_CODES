import java.util.*;
public class Binary_search{
    public static int Binary_sr(int arr[] , int n ,int target){
        int low=0;
        int high=n-1;
       // int mid=(low+high)/2;
        //modified formula do that (low+high) is in range of int -2^31 to 2^31-1
        int mid=low+(high-low)/2;
        while(low<=high){
            if(target==arr[mid]){
                return mid;
            }
            else if(target>arr[mid]){
                low = mid+1;
            }
            else if(target<arr[mid]){
                high=mid-1;
            }

            mid=low+(high-low)/2;
        }
        return -1;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        System.out.println(Binary_sr(arr,n,target));

    }
}
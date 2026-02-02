package Hashing;

import java.util.*;
import java.util.HashMap;

public class Hashing_HashMap{
    public static void main(String args[]){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("India",120);
        map.put("China",180);
        map.put("US",110);
        map.put("CHINA",200);
        map.put("US",90);

        if(map.containsKey("China")){
            System.out.println("Key exist with a value "+map.get("China"));
        }
        System.out.println(map);


        int arr[]={12,15,18};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int val : arr){
            System.out.print(val+" ");
        }
        System.out.println();
        //Both prints samething just that in firstway i am using iterator and updating index values
        //Iterating hashmap
        for(Map.Entry<String,Integer> e:map.entrySet()){
            System.out.print(e+" ");
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
}
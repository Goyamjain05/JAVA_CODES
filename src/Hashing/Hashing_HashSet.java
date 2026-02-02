package Hashing;

import java.util.HashSet;
import java.util.*;
import java.util.Iterator;

public class Hashing_HashSet {
    public static void main(String args[]){
        HashSet<Integer> set=new HashSet<>();

        //adding
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);
        //set.add(0);

        System.out.println(set);
        System.out.println(set.size());//only unique elements;

        //Search
        if(set.contains(3)){
            System.out.println("Set contains 3");
        }

        set.remove(2);
        if(!set.contains(2)){
            System.out.println("We removed 3");
        }



        Iterator it=set.iterator();
        //System.out.println("it.next() prints the element by hash order and not by insertion order \nYou are printing first element in internal hash bucket order "+it.next());

        while(it.hasNext()){
            System.out.print(it.next()+" ");
        }




    }
}
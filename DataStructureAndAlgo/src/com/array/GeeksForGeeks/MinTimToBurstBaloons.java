package com.array.GeeksForGeeks;

import java.util.HashMap;
import java.util.Map;

public class MinTimToBurstBaloons {
    public static void main(String[] args) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(1,1000);
        map.put(2,1000);

        for(Map.Entry<Integer,Integer> val: map.entrySet()){
            System.out.println("Key-> "+val.getKey()+" and Value-> "+val.getValue()+ "   hashcode-> "+val.hashCode());
        }
    }

}

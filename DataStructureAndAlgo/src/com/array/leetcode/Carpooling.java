package com.array.leetcode;
//https://leetcode.com/problems/car-pooling/description/
/*
Constraints:
1 <= trips.length <= 1000
trips[i].length == 3
1 <= numPassengersi <= 100
0 <= fromi < toi <= 1000
 */
public class Carpooling {
    public static void main(String[] args) {
        int[][] trips={{2,1,5},{3,3,7}};
        int capacity=4;
        System.out.println(carPooling(trips,capacity));
    }

    private static boolean carPooling(int[][] trips, int capacity) {
        int[] changes = new int[1001];

        for(int[] trip:trips){
            int passengers = trip[0];
            int start = trip[1];
            int end = trip[2];

            changes[start]+=passengers;
            changes[end]-=passengers;
        }

        int total = 0;
        for(int i=0;i<changes.length;i++){
            total+=changes[i];
            if(total > capacity){
                return false;
            }
        }
        return true;
    }
}

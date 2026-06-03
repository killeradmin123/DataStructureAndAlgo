package com.PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

public class LastWrightStone {
    public static void main(String[] args) {
        int[] stones={2,7,4,1,8,1};
        System.out.println(lastWeightStone(stones));
    }

    private static int lastWeightStone(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int stone:stones){
            maxHeap.add(stone);
        }
        while (maxHeap.size()>1)
        {
            int y=maxHeap.poll();
            int x=maxHeap.poll();
            if(y!=x){
                maxHeap.add(y-x);
            }
        }
        return maxHeap.isEmpty()?0:maxHeap.peek();
    }
}

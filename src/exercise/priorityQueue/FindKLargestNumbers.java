package exercise.priorityQueue;

import java.util.PriorityQueue;

public class FindKLargestNumbers {

    public static void main(String[] args) {
        int[] nums = {5, 1, 9, 3, 7, 6, 2};
        int k = 3;

        PriorityQueue<String> queue = new PriorityQueue<>();

        for (int num : nums) {
//            queue.offer()
            if(queue.size() > k) {

            }
        }
    }
}

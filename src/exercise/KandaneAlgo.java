package exercise;

public class KandaneAlgo {
    public static int maxSubarraySum(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        System.out.print("maxSoFar= " + maxSoFar);
        System.out.print("maxEndingHere= " + maxEndingHere);
        System.out.println("");
        for (int i = 1; i < nums.length; i++) {
            System.out.println("i= " + i + " nums[i] " + nums[i]);
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
            System.out.print("maxSoFar= " + maxSoFar);
            System.out.print(" maxEndingHere= " + maxEndingHere);
            System.out.println("");
        }

        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int result = maxSubarraySum(nums);

        System.out.println("Given array: " + java.util.Arrays.toString(nums));
        System.out.println("Maximum subarray sum: " + result);
    }
}

package leetcode;

import java.util.Arrays;

public class Sum3Closest {
    public int threeSumClosest(int[] nums, int target) {
        final int arrSize = nums.length;
        Arrays.sort(nums);
        int currentBest = nums[0] + nums[1] + nums[2];
        for (int i = 1; i < nums.length - 1; i++) {
            int left = i - 1;
            int right = i + 1;

            while (left >= 0 && right < arrSize) {
                int currSum = nums[left] + nums[right] + nums[i];
                if (Math.abs(currSum - target) < Math.abs(currentBest - target)) currentBest = currSum;
                if (target == currSum) return currSum;
                else if (target > currSum) {
                    right++;
                } else {
                    left--;
                }
            }
        }
        return currentBest;
    }
}

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            numToIndex.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int index = numToIndex.get(oldVal);
            nums[index] = newVal;

            numToIndex.remove(oldVal);
            numToIndex.put(newVal, index);
        }

        return nums;
    }
}

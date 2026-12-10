
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            map.remove(oldValue);
            map.put(newValue, index);
        }

        int[] result = new int[nums.length];

        for (int value : map.keySet()) {
            result[map.get(value)] = value;
        }

        return result;
    }
}


import java.util.Arrays;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        Arrays.sort(nums);

        int st = 0;
        int end = 1;

        while (end < nums.length) {

            if (nums[st] == nums[end]) {
                return true;
            }

            st++;
            end++;
        }

        return false;
    }
}

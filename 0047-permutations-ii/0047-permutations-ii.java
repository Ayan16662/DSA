
import java.util.*;

class Solution {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        solve(nums, 0, ans);

        return ans;
    }

    void solve(int[] nums, int index,
               List<List<Integer>> ans) {

        if (index == nums.length) {

            List<Integer> temp = new ArrayList<>();

            for (int x : nums) {
                temp.add(x);
            }

            ans.add(temp);
            return;
        }

        HashSet<Integer> set = new HashSet<>();

        for (int j = index; j < nums.length; j++) {

            if (set.contains(nums[j])) {
                continue;
            }

            set.add(nums[j]);
            swap(nums, index, j);
            solve(nums, index + 1, ans);
            swap(nums, index, j);
        }
    }

    void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
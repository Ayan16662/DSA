
import java.util.*;
class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {

        List<Integer> current = new ArrayList<>();

        solve(0, current, nums);

        return result;
    }
    public void solve(int index, List<Integer> current, int[] nums) {
        result.add(new ArrayList<>(current));
        for (int i = index; i < nums.length; i++) {

            current.add(nums[i]);
         
            solve(i + 1, current, nums);

            current.remove(current.size() - 1);
        }
    }
}


class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        solve(0, candidates, target, new ArrayList<>(), result);

        return result;
    }
    static void solve(int index, int[] arr, int target,
                      List<Integer> current,
                      List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

        if (arr[index] <= target) {
            current.add(arr[index]);
            solve(index, arr, target - arr[index], current, result);
            current.remove(current.size() - 1);
        }

        solve(index + 1, arr, target, current, result);
    }
}

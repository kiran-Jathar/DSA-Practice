
import java.util.*;

class Solution {

    private void solve(int[] nums, List<Integer> output, int index, List<List<Integer>> ans) {

        if (index >= nums.length) {
            ans.add(new ArrayList<>(output));
            return;
        }

        // Exclude
        solve(nums, new ArrayList<>(output), index + 1, ans);

        // Include
        int element = nums[index];

        List<Integer> newOutput = new ArrayList<>(output);
        newOutput.add(element);

        solve(nums, newOutput, index + 1, ans);
    }

    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();

        int index = 0;

        solve(nums, output, index, ans);

        return ans;
    }
}

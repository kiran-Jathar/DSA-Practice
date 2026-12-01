class Solution {

    void solve(int index, int[] arr, int target, List<Integer> output, Set<List<Integer>> set) {

        if (index == arr.length) {
            if (target == 0) {
                set.add(new ArrayList<>(output));
            }
            return;
        }

        // PICK
        if (arr[index] <= target) {
            output.add(arr[index]);

            solve(index + 1, arr, target - arr[index], output, set);

            // BACKTRACK
            output.remove(output.size() - 1);
        }

        while(index+1 <arr.length && arr[index] == arr[index+1]){
            index++;
        }

        // NOT PICK
        solve(index + 1, arr, target, output, set);
    }

    public List<List<Integer>> combinationSum2(
            int[] candidates, int target) {

        Arrays.sort(candidates);

        Set<List<Integer>> set = new HashSet<>();

        solve(0, candidates, target,new ArrayList<>(), set);

        return new ArrayList<>(set);
    }
}
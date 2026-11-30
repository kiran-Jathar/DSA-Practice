
class Solution {

    public static void solve(int index, int sum, int k, int n, List<List<Integer>> ans, ArrayList<Integer> ds) {

        // base
        if (ds.size() == k) {
            if (sum == n) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if (index > 9 || sum > n) {
            return;
        }

        // pick
        ds.add(index);
        solve(index + 1, sum + index, k, n, ans, ds);

        // backtrack
        ds.remove(ds.size() - 1);

        // not pick
        solve(index + 1, sum, k, n, ans, ds);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        // 1 pasun 9 paryent che combination jyachi sum n
        // and size k pahije

        List<List<Integer>> ans = new ArrayList<>();

        int index = 1;
        int sum = 0;

        solve(index, sum, k, n, ans, new ArrayList<Integer>());

        return ans;
    }
}

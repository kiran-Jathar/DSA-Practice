class Solution {

    private void solve (int [] nums, List<Integer> output, int index, List<List<Integer>> ans){


        // base 
        if(index >= nums.length){
            ans.add(new ArrayList<>(output));
            return;
        }

        // exlcude

        solve(nums,output, index+1, ans);

        // include 
        int element = nums[index];

        output.add(element);

        solve(nums, output,index+1, ans);

        // back
        output.remove(output.size()-1);
    }


    public List<List<Integer>> subsets(int[] nums) {
        /// fo final ans
        List<List<Integer>> ans=new ArrayList<>();

        // for every subset
        List<Integer> output = new ArrayList<>();

        solve(nums , output, 0, ans);

        return ans;
    }
}
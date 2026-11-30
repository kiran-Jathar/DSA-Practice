class Solution {

    public static int solve(int index, int sum, int nums[], int target, ArrayList<Integer> ds){

        // base
        if(index==nums.length){
            if(sum==target){
                return 1;
            }
            return 0;
        }

        //pick
        
        // if(sum <= target){
            int pick =solve(index+1 ,sum + nums[index], nums, target, ds);
        // }
        //back
        

        // not pick
        int notPick =solve(index +1, sum - nums[index], nums, target, ds);
        
        return pick + notPick;

    }
    public int findTargetSumWays(int[] nums, int target) {
        // count
        int index=0;
        int sum=0;

        return solve(index ,sum, nums, target, new ArrayList<Integer>());
    }
}
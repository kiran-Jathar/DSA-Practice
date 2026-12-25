class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        // 2 while

        int low=0;
        int high=0;
        int sum=0;

        int ans=Integer.MAX_VALUE;

        int n=nums.length;
        boolean flag=false;

        while(high<n){
            
            sum+=nums[high];

            while(sum>=target){
                flag=true;
                ans=Math.min(ans,high-low+1);
                sum-=nums[low];
                low++;
            }

            high++;
        }
        if(flag==false)return 0;

        return ans;

    }
}
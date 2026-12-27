class Solution {
    public int maxSubArray(int[] nums) {
        
        int high=0;
        int sum=0, ans=Integer.MIN_VALUE;;
        int n=nums.length;

        while(high<n){
            sum+=nums[high];

            if(nums[high]>sum){
                sum=nums[high];  // new array start
            }    



            

            ans=Math.max(sum,ans);
            
            high++;
        }
        return ans;
    }
}
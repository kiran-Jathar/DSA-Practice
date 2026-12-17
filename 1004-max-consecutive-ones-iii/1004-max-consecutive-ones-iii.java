class Solution {
    public int longestOnes(int[] nums, int k) {
        //  substring with min k zero ahet
        // and baki sagle 2 ahet

        // jar 0 >k asel tr shrink
        int zero=0;
        int one=0;

        int low=0;
        int ans=0;

        for(int high=0;high<nums.length;high++){

            
            if(nums[high]==1){
                one++;
            }
            else if(nums[high]==0){
                zero++;
            }

            while(zero>k ){
                 if(nums[low]==0) zero--;
                else one--;

                low++;
            }  
            
            ans=Math.max(ans,(high-low)+1);
           

        }
        return ans;
    }
}
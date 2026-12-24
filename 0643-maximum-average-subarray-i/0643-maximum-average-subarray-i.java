class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // max sum subarray

        int low=0;
        int sum=0;
        int n=nums.length;
        int ans=Integer.MIN_VALUE;;

        for(int high=0;high<n;high++){

            sum+=nums[high];

            if(high-low+1==k){

                ans=Math.max(ans,sum);               
                System.out.println(ans);

                sum=sum-nums[low];
                low++;
            }

        
        }
        return (double)ans/k;
    }
}
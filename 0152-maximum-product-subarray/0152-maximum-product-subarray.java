class Solution {
    public int maxProduct(int[] nums) {
        // min negative product  if jar prt negative ele aala tr to postive honar 
        // max positive product 
        // jar current gereater asle tr new subarray start karaycha


        int n=nums.length;

        // zero pasun start kela because 1ekch element asel tr toch product asel
        int maxPro=nums[0];
        int minPro=nums[0];

        int ans =nums[0];  // first la asn pn tecch asnar

        for(int i=1;i<n;i++){  
            
           int  curr=nums[i];

            int v1= curr;
            
            // product store krto curr and max , min cha
            int v2 = curr * maxPro;
            int v3= curr * minPro;

            // max and min product update kraycha 
            maxPro= Math.max(v1, Math.max(v2,v3));

            minPro= Math.min(v1, Math.min(v2,v3));


            ans= Math.max(ans, maxPro);

        }
        return ans;

    }
}
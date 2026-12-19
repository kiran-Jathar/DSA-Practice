class Solution {
    public int totalFruit(int[] fruits) {

        //  ashi substring it contain only two two type of number e.g.[1,2,1,2,1,1]

        // Approach
        // Brute
        // sagle substring kadhayche and check count
        
        // optimal
        // use sliding window
        // for count => Map

        /*
        if jar map size > 2 zali => then remove char from first  jo paryent map chi size <=2 hot nahi

        use two pointer low and high 

        */


        HashMap<Integer,Integer> map = new HashMap<>();

        int n = fruits.length;
        int low =0;
        int ans=0;

        for(int high=0; high<n; high++){
            
            // expand window
            map.put(fruits[high],map.getOrDefault(fruits[high], 0)+1);

            // shrink window
            while(map.size()>2){
                
                map.put(fruits[low] , map.get(fruits[low])-1 );

                if(map.get(fruits[low])==0){
                    map.remove(fruits[low]);
                }
                low++;
            }

            ans=Math.max(ans,(high-low)+1);
        }   
        return ans;
    }
}
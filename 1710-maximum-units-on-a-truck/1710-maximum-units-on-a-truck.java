class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

        int n=boxTypes.length;
        int ans=0;
        // KEY POINT : check PER UNIT (and think about that)

        for(int i=0;i<n && truckSize>0 ;i++){

            if(truckSize >= boxTypes[i][0]){

                ans+=(boxTypes[i][0]*boxTypes[i][1]);
                truckSize -= boxTypes[i][0];

            }
            else { 
                // other box madhle remaining ghetali (Jevdhe kami padat hote tevdhe)
                ans+= truckSize * boxTypes[i][1];
                truckSize=0;
                return ans;
            }

        }
        return ans;
    }
}
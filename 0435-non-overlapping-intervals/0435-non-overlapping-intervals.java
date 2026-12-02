class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        if(intervals.length==0) return 0;

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int count=0;
        for(int i=1;i<intervals.length;i++){

            if(intervals[i-1][1] > intervals[i][0]){
                count++;
                intervals[i][1] = intervals[i-1][1]; 
            }
        }



        return count;
    }
}

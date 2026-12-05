class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

       int low=0;
       int high=0;
       int count=0;
       
       while(low<=g.length-1 && high<=s.length-1){
        if(s.length<1){
            return 0;
        }

        if(g[low]<=s[high]){
            count++;
            low++;
        }
        high++;
       } 
       return count;
    }
}
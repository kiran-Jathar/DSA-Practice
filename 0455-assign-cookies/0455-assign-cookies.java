class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int child = g.length;
        int cookie = s.length;
        Arrays.sort(g);
        Arrays.sort(s);
       
        int count=0;
        int i=0;
        int j=0;
        
        while(i<child && j<cookie){
            if(s[j]>=g[i]){
                count++;
                i++;
            }
            j++;
        }
        return count;
    }
}
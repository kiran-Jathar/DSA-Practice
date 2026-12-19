class Solution {
    public int characterReplacement(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();

        int low=0;
        int ans=0;
        int max=0;
        int n=s.length();

        for(int high=0;high<n;high++){

            char ch=s.charAt(high);

            map.put(ch,map.getOrDefault(ch,0)+1);

            max=Math.max(max, map.get(ch));
            
            while((high-low+1) - max > k){

                char left=s.charAt(low);
                map.put(left,map.get(left)-1);
                low++;
            }

            ans=Math.max(ans,high-low+1);

        }
        return ans;
    }
}
class Solution {
    public char repeatedCharacter(String s) {
        int[] seen = new int[26]; 

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            seen[ch - 'a'] ++;

            if (seen[ch - 'a']==2) {  
                return ch; 
            }
            
        }
        
        return ' ';
    }
}

class Solution {
    public String longestPalindrome(String s) {
        
        int n=s.length();

        if(n==1)return s;

        String ans = new String();
        int maxlen=0;
        for(int i=0; i<n; i++){

            for(int j=i; j<n; j++){

                String subStr=s.substring(i,j+1);

                if(subStr.length() > maxlen && isPalindrom(subStr)){
                    ans=subStr;
                    maxlen=subStr.length();
                }
            }
        }
        return ans;
    }

    boolean isPalindrom(String str){
        int low=0;
        int high=str.length()-1;

        while(low<=high){
            if(str.charAt(low)==str.charAt(high)){
                high--;
                low++;
                continue;
            }
            return false;
        }
        return true;
    }
}
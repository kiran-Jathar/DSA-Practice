class Solution {
    boolean isPalindrome(String str){
        int low=0;
        int high=str.length()-1;

        while(low<=high){
            if(str.charAt(low)==str.charAt(high)){
                low++;
                high--;
                continue;
            }
            return false;
        }
        return true;
    }

    public int countSubstrings(String s) {
        
        int n=s.length();

        int count =0;
        for(int i=0;i<n;i++){

            for(int j=i;j<n;j++){

                String subStr=s.substring(i,j+1);

                if(isPalindrome(subStr)){
                    count++;
                }
            }
        }

        return count;
    }
}
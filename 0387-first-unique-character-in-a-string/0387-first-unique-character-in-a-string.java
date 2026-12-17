class Solution {
    public int firstUniqChar(String s) {
        
        int arr[]= new int [128];

        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)]++;
        }

        for(int i=0;i<s.length();i++){
            int ch =s.charAt(i);
            if(arr[ch]==1)return i;
        }
        return -1;
    }
}
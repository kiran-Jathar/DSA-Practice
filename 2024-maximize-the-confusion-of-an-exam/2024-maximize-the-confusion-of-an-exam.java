class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int n = answerKey.length();

        int low = 0;
        int maxFreq = 0;
        int ans = 0;

        for (int high = 0; high < n; high++) {

            char rightChar = answerKey.charAt(high);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            maxFreq = Math.max(maxFreq, map.get(rightChar));

            while ((high - low + 1) - maxFreq > k) {

                char leftChar = answerKey.charAt(low);

                map.put(leftChar, map.get(leftChar) - 1);

                low++;
            }


            // if(((high-low+1)-maxFreq) == k){
                ans = Math.max(ans, high - low + 1);
            // }

            System.out.print(ans);
        }
        return ans;
    }
}

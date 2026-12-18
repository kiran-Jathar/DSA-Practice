class Solution {
    public int totalFruit(int[] fruits) {

        int one = fruits[0];
        int two = fruits[0];

        int countOne = 1;
        int countTwo = 0;

        int low = 0;
        int ans = 1;

        for (int high = 1; high < fruits.length; high++) {

            if (fruits[high] == one) {
                countOne++;
            }
            else if (fruits[high] == two) {
                countTwo++;
            }
            else {

                // Shrink until one fruit type count becomes 0
                while (countOne > 0 && countTwo > 0) {

                    if (fruits[low] == one)
                        countOne--;
                    else
                        countTwo--;

                    low++;
                }

                // Replace the fruit type whose count became 0
                if (countOne == 0) {
                    one = two;
                    countOne = countTwo;

                    two = fruits[high];
                    countTwo = 1;
                }
                else {
                    two = fruits[high];
                    countTwo = 1;
                }
            }

            ans = Math.max(ans, high - low + 1);
        }

        return ans;
    }
}
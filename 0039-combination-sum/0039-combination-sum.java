class Solution {

    private void findCombinations(int index, int []arr , int target, List<List<Integer>> ans, List<Integer> ds){

        //base
        if(index == arr.length){
            if(target == 0){  // target zero zal pahije bcz target madhun index minus krtoy
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if(arr[index] <= target){ // Target peksha index less pahiije
            ds.add(arr[index]);
            
            //pick
            findCombinations(index, arr, target-arr[index], ans, ds);
            
            // back
            ds.remove(ds.size()-1);
        }

        // pick not
        findCombinations(index + 1, arr, target, ans, ds);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans= new ArrayList<>();

        int index=0;
        findCombinations(index, candidates, target, ans, new ArrayList<>());
        return ans;
    }
}
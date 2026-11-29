class Solution {
    public static void solve(int index, int arr[],
                            List<Integer>op, List<List<Integer>> ans){
        
        //base
        if(index >=arr.length){
            ans.add(new ArrayList(op));
            return;
        }
            
        // pick
        op.add(arr[index]);
        solve(index+1, arr, op, ans);
        
        // backtrack
        op.remove(op.size()-1);
        
        // not pick
        solve(index+1, arr, op, ans);    
        
    }
    public List<List<Integer>> subsets(int arr[]) {
        int index=0;
        
        List<List<Integer>> ans=new ArrayList<>();
        
        List<Integer> op=new ArrayList<>();
        
        
        // call 
        solve(index, arr, op, ans);
        
        return ans;
    }
}
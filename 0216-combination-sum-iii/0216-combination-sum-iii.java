class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();

        sum(1, 0, k, n, ans, new ArrayList<>());
        return ans;
    }

    public void sum(int ind, int sum, int k, int target, List<List<Integer>> ans, List<Integer>ds){
        //BASE CONDITION
        if(sum == target){
            if(k == 0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
         if (ind > 9 || sum > target || k == 0) {
            return;
        }
        //PICK
        ds.add(ind);
        sum(ind+1, sum+ind, k-1, target, ans , ds);
        ds.remove(ds.size()-1);

        //NOT PICK
        sum(ind+1, sum, k, target, ans, ds);
    }
}
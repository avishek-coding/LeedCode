class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        backTracking(0, nums, ans, new ArrayList<>());

        return ans;
    }

    public void backTracking(int ind, int[] arr,
            List<List<Integer>> ans, List<Integer> ds) {

        if(ind == arr.length) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        ds.add(arr[ind]);
        backTracking(ind + 1, arr, ans, ds);
        ds.remove(ds.size() - 1);

        while(ind + 1 < arr.length && arr[ind] == arr[ind + 1]) {
            ind++;
        }

        backTracking(ind + 1, arr, ans, ds);
    }
}
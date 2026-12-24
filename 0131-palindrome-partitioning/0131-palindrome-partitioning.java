class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), ans);

        return ans;
        
    }

    public boolean isPalindrome(String s, int start, int end){
        while(start<end){
            if(s.charAt(start)==s.charAt(end)){
                start++;
                end--;
            }else{
                return false;
            }
        }
        return true;
    }

    public void backtrack(String s, int ind, List<String> ds, List<List<String>> ans){
        if(ind == s.length()){
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int i = ind; i<s.length(); i++){
            if(isPalindrome(s, ind, i)){
                ds.add(s.substring(ind, i+1));

                backtrack(s, i+1, ds, ans);

                ds.remove(ds.size()-1);
            }
        }
    }
}
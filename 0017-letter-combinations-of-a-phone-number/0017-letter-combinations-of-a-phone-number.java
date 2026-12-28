class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        if(digits.length()==0){
            return ans;
        }
        backtracking(digits, 0, "",ans);
        return ans;
    }

    public void backtracking(String digit, int ind, String current, List<String>ans){
        if(ind == digit.length()){
            ans.add(current);
            return;
        }
        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        String letter = map[digit.charAt(ind)-'0'];
        for(int i=0; i<letter.length(); i++){
            backtracking(digit, ind+1, current+letter.charAt(i), ans);
        }
    }
}
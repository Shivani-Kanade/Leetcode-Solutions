class Solution {
    public int titleToNumber(String st) {
        int ans = 0;
        for(char c : st.toCharArray()){
            ans = ans*26+(c-'A'+1);
        }
        return ans;
        
    }
}
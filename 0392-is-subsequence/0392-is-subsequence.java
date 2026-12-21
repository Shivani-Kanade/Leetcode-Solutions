class Solution {
    public boolean isSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        int sp=0 , tp=0;
        while(sp<m && tp <n){
            if(s.charAt(sp) == t.charAt(tp)) sp++;
            tp++;
        }
        return sp == m;
    }
}
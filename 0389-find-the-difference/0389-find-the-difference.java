class Solution {
    public char findTheDifference(String s, String t) {
        char c =0;
        for(int i=0;i<t.length();i++){
            if(s.length()>i){
                c^=s.charAt(i);
                c^=t.charAt(i);
            }
            else {
                c^=t.charAt(i);
            }
        }
        return c;
    }
}
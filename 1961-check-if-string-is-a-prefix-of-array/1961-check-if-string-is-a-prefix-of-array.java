class Solution {
    public boolean isPrefixString(String s, String[] words) {
       
        int len = s.length();
        int c=0;
        StringBuilder q = new StringBuilder();
        for(int i=0;i<words.length;i++){
            if(words[i].length() <= s.length() && c<s.length()){
                c+=words[i].length();
                q.append(words[i]);
            }
            else break;
        }
        return s.equals(q.toString());

    }
}
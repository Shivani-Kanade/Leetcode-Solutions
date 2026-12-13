class Solution {
    public boolean isPalindrome(String s) {
        if(s.isEmpty()){
            return true;
        }
        int st = 0 , la = s.length()-1;
       
        while(st<=la){
            char f = s.charAt(st);
            char l = s.charAt(la);
            if(!Character.isLetterOrDigit(f)) st++;
            else if(!Character.isLetterOrDigit(l)) la--;
            else {
                if(Character.toLowerCase(f) != Character.toLowerCase(l)) return false;
                st++;
                la--;
            }
        }
        return true;
    }
}
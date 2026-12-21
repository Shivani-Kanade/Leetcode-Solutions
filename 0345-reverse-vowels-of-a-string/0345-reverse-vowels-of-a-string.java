class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        int low = 0;
        int high = sb.length()-1;
        while(low<high){
            char f = sb.charAt(low);
            char l = sb.charAt(high);
            if(!IsVowel(f)) low++;
            if(!IsVowel(l)) high--;
            if(IsVowel(f) && IsVowel(l)){
                char temp= f;
                sb.setCharAt(low, l);
                sb.setCharAt(high, temp);
                low++;
                high--;
            }

        }
        return sb.toString();
        
    }
    public boolean IsVowel(Character c){
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' ||c == 'E' || c == 'I' ||c == 'O' || c == 'U' ) return true;
        return false;
    }
}
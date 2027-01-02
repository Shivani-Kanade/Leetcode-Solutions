class Solution {
    public int secondHighest(String s) {
        int x =-1 , x1 = -1;
        for(char c : s.toCharArray()){
            if (Character.isDigit(c)) {
            int cu = c - '0';

            if (cu > x) {
                x1 = x;
                x = cu;
            }
            else if (cu < x && cu > x1) {
                x1 = cu;
            }
        }
       
    }
     return x1;
}
}
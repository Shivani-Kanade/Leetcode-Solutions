class Solution {
    public String convertToTitle(int num) {
        StringBuilder str = new StringBuilder();
        while(num>0){
            num--;
            int curr = num%26;
            num/=26;
            str.append((char)(curr + 'A'));

        }
        return str.reverse().toString();
    }
}
class Solution {
    public int secondHighest(String s) {
        int max = -1,second_max = -1;
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit>max){
                    second_max = max;
                    max = digit;
                }
                else if(digit > second_max && digit!=max){
                    second_max = digit;
                }
            }
        }
        return second_max;
    }
}
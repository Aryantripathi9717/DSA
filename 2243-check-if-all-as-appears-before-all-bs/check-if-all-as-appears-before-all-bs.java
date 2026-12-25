class Solution {
    public boolean checkString(String s) {
        char check = 'a';
        for(char ch : s.toCharArray()){
            if(ch=='b') check = ch;
            else if(ch=='a' && check=='b') return false;
        }
        return true;
    }
}
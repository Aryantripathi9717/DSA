class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder(s);
        for(int i=1;i<ans.length();i+=2){
            char ch = ans.charAt(i-1);
            int num = ans.charAt(i) - '0';
            ans.setCharAt(i,(char)(ch+num));
        }
        return ans.toString();
    }
}
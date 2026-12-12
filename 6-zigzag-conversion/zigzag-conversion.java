class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 || numRows == s.length() || numRows > s.length()) return s;
        int legit  = 2*numRows - 2;
        int secLegit = 0;
        String ans = "";
        for(int i=0;i<numRows;i++){
            int index = i;
            boolean flag = true;
            while(index<s.length()){
                ans += s.charAt(index);
                if(i==0 || i==numRows-1){
                    index += legit + secLegit;
                }else{
                    index =  flag ? index + legit : index + secLegit;
                    flag = !flag;
                }
            }
            legit -= 2;
            secLegit += 2;
        }
        return ans;
    }
} 
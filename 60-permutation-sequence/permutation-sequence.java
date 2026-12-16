class Solution {
    String ans = "";
    int count = 0;
    public String getPermutation(int n, int k) {
        String s = "";
        for(int i=1;i<=n;i++){
            s += String.valueOf(i);
        }
  

        findPermutation(s,k,"");
        return ans;
    }

    public void findPermutation(String s, int k , String curr){
        if(s.length()==0){
            count += 1;
            if(count==k) ans = curr;
            return;
        }

        for(int i=0;i<s.length();i++){
            char st = s.charAt(i);

            String c = s.substring(0,i) + s.substring(i+1);
            
            findPermutation(c,k,curr + st);
        }

    }
}
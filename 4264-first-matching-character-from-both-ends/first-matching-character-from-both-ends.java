class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for(int i=0;i<=n/2;i++){
            if(s.charAt(i)==s.charAt(n-i-1)) return i;
        }
        
        // int low = 0, high = n-1, index = -1;
        // while(low<=high){
        //     if(s.charAt(low)==s.charAt(high)){
        //         return index+1;
        //     }
        //     low++;
        //     index++;
        //     high--;
        // }
        return -1;
        
    }
}
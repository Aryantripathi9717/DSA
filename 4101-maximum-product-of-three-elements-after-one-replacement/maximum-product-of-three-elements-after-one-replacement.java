class Solution {
    public long maxProduct(int[] nums) {
        int m = 0,n=0;

        for(int i : nums){
            int num = Math.abs(i);
            if(num > m){
                n = m;
                m = num;
            }else if(num>n) n = num;
        }
        return (long)n*m*100000;
    }
}
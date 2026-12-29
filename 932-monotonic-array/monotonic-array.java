class Solution {
    public boolean isMonotonic(int[] nums) {
        if(nums.length<2) return true;
        int flag = 0;
        if(nums[0]==nums[1]) flag = 1;
        boolean check = nums[0]>nums[1];
        for(int i=1;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]) continue;
            boolean temp = nums[i]>nums[i+1];
            if(flag==1){
                check = temp;
                flag = 0;
            }
            if(temp!=check) return false;
        }
        return true;
    }
}
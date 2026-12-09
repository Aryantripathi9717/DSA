class Solution {
    int ans = 0;
    public int subsetXORSum(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return ans;
    }

    void backtrack(int[] nums, int index, ArrayList<Integer> curr){
        if(index==nums.length){
            int xor = 0;
            for(int i : curr) xor ^= i;
            ans += xor;
            return;
        }
        curr.add(nums[index]);
        backtrack(nums,index+1,curr);
        curr.remove(curr.size()-1);
        backtrack(nums,index+1,curr);

    }
}
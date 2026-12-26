class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOnBulbs = new boolean[101];
        
        for(int i : bulbs){
            isOnBulbs[i] = !isOnBulbs[i];
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<101;i++){
            if(isOnBulbs[i]) ans.add(i);
        }
        return ans;
    }
}
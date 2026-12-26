class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean [] state =new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int light=bulbs.get(i);
            state[light] = !state [light];
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(state[i]){
                ans.add(i);
            }
        }
        return ans;
    
    }
}
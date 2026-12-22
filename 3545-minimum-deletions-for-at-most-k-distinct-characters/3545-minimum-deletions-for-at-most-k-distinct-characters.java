class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character,Integer> m=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(m.containsKey(ch)){
                m.put(ch,m.get(ch)+1);
            }else{
                m.put(ch,1);
            }
        }
        int n=m.size();
        if(m.size()<=k){
            return 0;
        }
        ArrayList<Integer> list=new ArrayList<>(m.values());
        Collections.sort(list);
        int remove=m.size()-k;
            int ans=0;
        for(int i=0;i<remove;i++){
            ans+=list.get(i);
        }
        return ans;
    }
}
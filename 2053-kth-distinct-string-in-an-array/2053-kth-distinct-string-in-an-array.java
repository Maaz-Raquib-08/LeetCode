class Solution {
    public String kthDistinct(String[] arr, int k) {
       HashMap<String, Integer> nums = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            nums.put(arr[i], nums.getOrDefault(arr[i], 0) + 1);
        }

        for(int i=0;i<arr.length;i++){
            if(nums.get(arr[i])==1){
                k--;
            }
            if(k==0){
                return arr[i];
            }
        }
        return "";

    }
}
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            
        }
        int maxFreq=0;
        int freq=0;
        int ans=0;
        for(int num:map.keySet()){
            freq=map.get(num);
            if(maxFreq<freq){
                maxFreq=freq;
                ans=num;
            }

        }
        return ans;
    }
}
class Solution {
    
    
    public boolean hasDuplicate(int[] nums) {
        
        Map<Integer,Integer> frequences =  new HashMap<Integer,Integer>();


        for (int i= 0; i < nums.length;i++){
            if (frequences.containsKey(nums[i])){
                return true;
            }
            else {
                frequences.put(nums[i],1);
            }
        }
        return false;
    
    }


}
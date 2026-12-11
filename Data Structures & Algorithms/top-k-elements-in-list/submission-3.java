class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
    
       Map<Integer,Integer>  freq = new HashMap<Integer,Integer>(); 
    
       
       for (int i=0; i < nums.length; i++){
          if (freq.containsKey(nums[i])){
              freq.put(nums[i],freq.get(nums[i])+1);
          }  
          else {
              freq.put(nums[i],1);
          }

       }
    
       return freq.entrySet().stream()
       .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
       .limit(k)
       .mapToInt(Map.Entry::getKey).toArray();
         
    
    }
}

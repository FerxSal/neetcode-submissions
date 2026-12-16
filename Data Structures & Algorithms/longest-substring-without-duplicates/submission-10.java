class Solution {
    
    public int lengthOfLongestSubstring(String s) {

     Map<Character,Integer> map = new HashMap<Character,Integer>(); 
     
     int left = 0;
     int maxLength = 0;   


      if (s.isEmpty()){
        return 0;
      }
 
     for(int i=0; i < s.length(); i++) {
            
       Character current = s.charAt(i); 

       if (map.containsKey(current)){
          
         left = Math.max(left, map.get(current)+1);
         
       } 

       map.put(current,i);
       maxLength = Math.max(maxLength, i - left +1);
           
     }

      return maxLength;

    }



}

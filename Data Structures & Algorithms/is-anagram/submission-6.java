class Solution {
    
    
    public boolean isAnagram(String s, String t) {

       Map<Character,Integer> anagram = new HashMap<Character,Integer>();

       if (s.length() != t.length()){
          return false;
       }

       for (int i=0; i< s.length();i++){
           
           Character ch = s.charAt(i);
           anagram.put(ch,anagram.getOrDefault(ch, 0) + 1);
       }
        
       for (int j=0; j < t.length();j++){
          
          Character ch = t.charAt(j);
       
          if (anagram.containsKey(ch)){  
           anagram.put(ch,anagram.get(ch)-1);
          }

          if (!anagram.containsKey(ch)){
             return false;
          }

         if (anagram.get(ch) < 0){
            return false;
         }
         
       }
     
       return true;
    }
}

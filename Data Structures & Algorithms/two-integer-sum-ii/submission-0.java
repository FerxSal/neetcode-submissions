class Solution {
    
    public int[] twoSum(int[] numbers, int target) {

      Map<Integer,Integer> res = new HashMap<>(); 

     for (int i=0; i < numbers.length; i++){

       int compliment = target - numbers[i];
       
       if (res.containsKey(compliment)){
          return new int[] {res.get(compliment) + 1,i + 1};

       } 

       res.put(numbers[i],i); 
     }

     return new int[]{};

    }


}

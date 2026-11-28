class Solution {
      public int singleNumber(int[] nums) {
        
       int results = 0;
       for (int i = 0 ; i<nums.length ; i++){
        results = results ^ nums[i];
       }
       return results;
    }
}
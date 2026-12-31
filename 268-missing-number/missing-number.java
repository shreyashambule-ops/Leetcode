class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
       int n =nums.length;
       int j=0;
      
       for(int num:nums){
        while(num==j){
            j++;
    
       }
       }
       return j;
    }
}
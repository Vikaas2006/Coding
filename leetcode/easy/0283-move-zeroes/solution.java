class Solution {
    public void moveZeroes(int[] nums) {
        int count=0;
        int n=nums.length;
        int numbers[]=new int[n];
        int index=0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != 0) {
                nums[index] = nums[i];
                index++;
            }
        }

        // Fill remaining positions with zeros
        while(index < nums.length) {
            nums[index] = 0;
            index++;
        }
        
    }
}
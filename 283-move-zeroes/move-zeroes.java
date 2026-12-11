class Solution {
    public void moveZeroes(int[] nums) {
        int left =0;
        for(int rigth =0;rigth<nums.length;rigth++){

            if(nums[rigth]!=0){

                int temp = nums[rigth];
                nums[rigth] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
}
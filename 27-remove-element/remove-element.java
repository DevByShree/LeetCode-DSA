class Solution {
    public int removeElement(int[] nums, int val) {
        ArrayList<Integer> lst = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                lst.add(nums[i]);
            }
        }

        int k = lst.size();
        
        for(int i=0;i<k;i++){
            nums[i]=lst.get(i);
        }
        return k;
            
    }
}
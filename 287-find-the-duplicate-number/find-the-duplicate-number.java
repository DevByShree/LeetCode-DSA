class Solution {
    public int findDuplicate(int[] nums) {
       Set<Integer> mp = new HashSet<>();

        for(int i : nums){
            if(mp.contains(i)){
                return i;
            }
            mp.add(i);
        }
        return 0;
    }
}
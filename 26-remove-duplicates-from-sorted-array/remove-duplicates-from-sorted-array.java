class Solution {
    public int removeDuplicates(int[] nums) {

        Set<Integer> st = new TreeSet<>();

        for(int i : nums){
            st.add(i);
        }
        int k = st.size();

        int index =0;
        for(int i : st){
            nums[index] = i;
            index++;
        }
        return k;

    }
}
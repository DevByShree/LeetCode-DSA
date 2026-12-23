class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        ArrayList<Integer>lst = new ArrayList<>();

        for(int i=0; i < m ;i++){
            lst.add(nums1[i]);
            
        }
        for(int j=0; j < n ;j++){
            lst.add(nums2[j]);
            
        }
        
        Collections.sort(lst);
        for(int i=0;i<lst.size();i++){
            nums1[i] = lst.get(i);
        }
    }
}
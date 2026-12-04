class Solution {
    public int firstMatchingIndex(String s) {
        for(int i=0;i<s.length();i++){
            int j = s.length() - 1 -i;
            if(s.charAt(i)==s.charAt(j)){
                return i;
            }
        }
        return -1;
    }
}
class Solution {
    public int secondHighest(String s) {

        ArrayList<Integer> ar = new  ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num = Character.getNumericValue(s.charAt(i));
                if(!ar.contains(num)){
                    ar.add(num);
                }
            }
        }
        Collections.sort(ar);

        if(ar.size()<2){
            return -1;
        }
        return ar.get(ar.size()-2);
        
    }
}
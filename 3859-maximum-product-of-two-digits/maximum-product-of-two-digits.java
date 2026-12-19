class Solution {
    public int maxProduct(int n) {
      
      ArrayList<Integer> list = new ArrayList<>();
      
      while(n> 0){
        int unit = n % 10;
        list.add(unit);
        n = n /10;
      }
    list.sort(null);
    // Collections.sort(list);
        
        return list.get(list.size() - 1) * list.get(list.size() - 2);
    }
}
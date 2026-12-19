class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder sb = new StringBuilder();

        for(int x = 0;x<words.length;x++){
            sb.append(words[x]);
        
        if(sb.length()>s.length()){
            return false;
        }if(sb.toString().equals(s)){
            return true;
        }
    }
    return false;
    }
}
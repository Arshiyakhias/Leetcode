class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String check=new String();
        for(String word:words){
            check=check+word;
            if(check.equals(s)){
                return true;
            }
            else{
                continue;
            }
        }
        return false;
        
    }
}
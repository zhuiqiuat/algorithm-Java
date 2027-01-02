public class P1961 {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder now = new StringBuilder();
        for(String s1 : words){
            now.append(s1);
            if(now.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}

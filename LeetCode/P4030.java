public class P4030 {
    public boolean isPalindromic(String s) {
        StringBuilder s1 = new StringBuilder();
        for(char c : s.toCharArray()){
            StringBuilder tmp = new StringBuilder();
            for(int j = 0;j < 8;j++){
                tmp.append(c % 2);
                c /= 2;
            }
            s1.append(tmp.reverse());
        }
        StringBuilder s2 = new StringBuilder(s1);
        return s1.toString().equals(s2.reverse().toString());
    }
}

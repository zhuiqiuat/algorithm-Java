public class P1328 {
    public String breakPalindrome(String palindrome) {
        if(palindrome.length() == 1){
            return "";
        }
        char[] s = palindrome.toCharArray();
        boolean ok = false;
        for(int i = 0;i < s.length / 2;i++){
            if(s[i] != 'a'){
                s[i] = 'a';
                ok = true;
                break;
            }
        }
        if(!ok){
            s[s.length - 1] = 'b';
        }
        return new String(s);
    }
}

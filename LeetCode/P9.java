public class P9 {
    public boolean isPalindrome(int a) {
        int x = a;
        int y = 0;
        while(a > 0){
            y *= 10;
            y += a % 10;
            a /= 10;
        }
        return x == y;
    }
}

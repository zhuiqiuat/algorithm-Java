public class P4062 {
    public boolean canTransform(int[] source, int[] target) {
        long sum1 = 0;
        long sum2 = 0;
        for(int x : source){
            sum1 += x;
        }
        for(int x : target){
            sum2 += x;
        }
        return sum1 == sum2;
    }
}

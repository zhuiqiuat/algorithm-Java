public class P4098 {
    public long minimumMaxValue(int n, int index, int value) {
        if(value == 1){
            return -1;
        }
        long min = value;
        for(long i = 2;i * i <= value;i++){
            if(value % i == 0){
                min = i;
                break;
            }
        }
        if(index != 0 && value - min - (index - 1) * 2L <= 0){
            return -1;
        }
        if(index + 1 == n){
            return value;
        }
        return value + min + (n - index - 2L) * 2;
    }
}

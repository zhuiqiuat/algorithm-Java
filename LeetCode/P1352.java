import java.util.ArrayList;
import java.util.List;

public class P1352 {
    class ProductOfNumbers {

        List<Integer> list = new ArrayList<>();
        int last = -1;

        public ProductOfNumbers() {
            list.add(1);
        }

        public void add(int num) {
            if(num != 0){
                list.add(num * list.getLast());
            }else{
                list.clear();
                list.add(1);
            }
        }

        public int getProduct(int k) {
            if(list.size() > k){
                return list.getLast() / list.get(list.size() - k - 1);
            }else{
                return 0;
            }
        }
    }
}

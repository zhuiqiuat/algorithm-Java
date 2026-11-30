import java.util.HashMap;
import java.util.Map;

public class P1357 {
    class Cashier {

        int n,discount,cnt = 0;
        Map<Integer,Integer> mp = new HashMap<>();

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            for(int i = 0;i < products.length;i++){
                mp.put(products[i],prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            cnt++;
            double sum = 0;
            for(int i = 0;i < product.length;i++){
                sum += mp.get(product[i]) * amount[i];
            }
            if(cnt % n == 0){
                sum *= (1.0 - discount / 100.0);
            }
            return sum;
        }
    }
}

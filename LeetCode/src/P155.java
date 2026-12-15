public class P155 {
    class MinStack {

        private static final int N = 30000;

        static int[] st1 = new int[N];
        static int[] st2 = new int[N];
        int sz = 0;

        public MinStack() {
            sz = 0;
        }

        public void push(int value) {
            st1[sz] = value;
            st2[sz] = value;
            if(sz > 0){
                st2[sz] = Math.min(value,st2[sz - 1]);
            }
            sz++;
        }

        public void pop() {
            sz--;
        }

        public int top() {
            return st1[sz - 1];
        }

        public int getMin() {
            return st2[sz - 1];
        }
    }
}

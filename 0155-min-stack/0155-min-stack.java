
import java.util.*;

class MinStack {

    Stack<Integer> st;
    Stack<Integer> minSt;

    MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }

    void push(int val) {
        st.push(val);

        if (minSt.isEmpty() || val <= minSt.peek()) {
            minSt.push(val);
        }
    }

    void pop() {
        if (st.isEmpty()) return;

        int x = st.pop();

        if (x == minSt.peek()) {
            minSt.pop();
        }
    }

    int top() {
        return st.peek();
    }

    int getMin() {
        return minSt.peek();
    }
}

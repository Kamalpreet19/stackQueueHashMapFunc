/*Problem: For each day in a stock price array, calculate the span (number of consecutive days the 
price was less than or equal to the current day's price).
Hint: Use a stack to keep track of indices of prices in descending order. */
import java.util.*;
public class StockSpan {

    public static void main(String[] args) {

        int prices[] = {100, 80, 60, 70, 60, 75, 85};
        int n = prices.length;

        int span[] = new int[n];
        Stack<Integer> st = new Stack<>();

        st.push(0);
        span[0] = 1;

        for (int i = 1; i < n; i++) {
            while (!st.isEmpty() && prices[st.peek()] <= prices[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                span[i] = i + 1;  
            } else {
                span[i] = i - st.peek();
            }

            st.push(i);
        }

        System.out.println("Stock Spans: " + Arrays.toString(span));
    }
}


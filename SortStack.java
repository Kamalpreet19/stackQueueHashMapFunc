/*Problem: Given a stack, sort its elements in ascending order using recursion.
Hint: Pop elements recursively, sort the remaining stack, and insert the popped element back 
at the correct position */
import java.util.*;
public class SortStack {
     static Stack<Integer> st = new Stack<>();

    static void insertSorted() {
        int x = st.pop();     

        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }

        int top = st.pop();
        st.push(x);
        insertSorted();        
        st.push(top);
    }

    
    static void sortStack() {
        if (st.isEmpty()) return;

        int x = st.pop();

        sortStack();          
        st.push(x);
        insertSorted();       
    }

    public static void main(String[] args) {

        st.push(30);
        st.push(10);
        st.push(50);
        st.push(20);

        System.out.println("Original: " + st);

        sortStack();

        System.out.println("Sorted: " + st);
    }
}


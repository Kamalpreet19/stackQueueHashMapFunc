/*Problem: Design a queue using two stacks such that enqueue and dequeue operations are 
performed efficiently.
Hint: Use one stack for enqueue and another stack for dequeue. Transfer elements between 
stacks as needed */

import java.util.*;

public class ImplementQueue {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    void enqueue(int x) {
        s1.push(x);
    }

    int dequeue() {
        if (s1.isEmpty() && s2.isEmpty()) {
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    public static void main(String[] args) {
        ImplementQueue q = new ImplementQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        q.enqueue(40);
        System.out.println(q.dequeue());
    }
}

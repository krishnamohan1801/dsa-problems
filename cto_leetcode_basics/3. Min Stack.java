//Leetcode problem 155 

// approach 1
/* 
import java.util.Stack;

class Node {
    int val;
    int min;

    public Node(int v, int m) {
        this.val = v;
        this.min = m;
    }
}

class MinStack {
    Stack<Node> stack;

    public MinStack() {
        stack = new Stack<Node>();
    }

    public void push(int val) {
        if (stack.isEmpty()) {
            stack.push(new Node(val, val));
            return;
        }

        Node nodeTop = stack.peek();
        int minTop = nodeTop.min;

        if (val < minTop) {
            stack.push(new Node(val, val));
        } else {
            stack.push(new Node(val, minTop));
        }
    }

    public void pop() {
        if (stack.isEmpty()) {
            return;
        }

        stack.pop();
    }

    public int top() {
        if (stack.isEmpty()) {
            return -1;
        }

        Node nodeTop = stack.peek();
        return nodeTop.val;
    }

    public int getMin() {
        if (stack.isEmpty()) {
            return -1;
        }

        Node nodeTop = stack.peek();
        return nodeTop.min;
    }
}
*/







// approach 2

/* 
import java.util.Stack;

class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<Integer>();
        minStack = new Stack<Integer>();
    }

    public void push(int val) {
        // T: O(1), S: O(1)

        if (stack.isEmpty()) {
            stack.push(val);
            minStack.push(val);
            return;
        }

        stack.push(val);

        if (val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        // T: O(1), S: O(1)

        if (stack.isEmpty()) {
            return;
        }

        int val = stack.pop();

        if (val == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        // T: O(1), S: O(1)

        if (stack.isEmpty()) {
            return -1;
        }

        return stack.peek();
    }

    public int getMin() {
        // T: O(1), S: O(1)

        if (stack.isEmpty()) {
            return -1;
        }

        return minStack.peek();
    }
}

*/




// approach 3

import java.util.Stack;

class MinNode 
{
    int min;
    int count;

    public MinNode(int m, int c) {
        this.min = m;
        this.count = c;
    }
}

class MinStack 
{
    Stack<Integer> stack;
    Stack<MinNode> minStack;

    public MinStack() {
        stack = new Stack<Integer>();
        minStack = new Stack<MinNode>();
    }

    public void push(int val) 
    {
        // T: O(1)

        if (stack.isEmpty()) {
            stack.push(val);
            minStack.push(new MinNode(val, 1));
            return;
        }

        stack.push(val);

        MinNode minTop = minStack.peek();

        if (minTop.min == val) {
            minTop.count++;
        } else if (val < minTop.min) {
            minStack.push(new MinNode(val, 1));
        }
    }

    public void pop() 
    {
        // T: O(1)

        if (stack.isEmpty()) {
            return;
        }

        int val = stack.pop();

        MinNode minTop = minStack.peek();

        if (minTop.min == val) {
            if (minTop.count == 1) {
                minStack.pop();
            } else {
                minTop.count--;
            }
        }
    }

    public int top() 
    {
        // T: O(1)

        if (stack.isEmpty()) {
            return -1;
        }

        return stack.peek();
    }

    public int getMin() {
        // T: O(1)

        if (stack.isEmpty()) {
            return -1;
        }

        return minStack.peek().min;
    }
}


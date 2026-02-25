class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackMethods {
    Node top;

    StackMethods() {
        top = null;
    }

    void push(int data) {    // O(1)
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    void pop() {             // O(1)
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Popped value = " + top.data);
        top = top.next;
    }

    int peek() {             // O(1)
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    void display() {         // O(n)
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

public class stackll{
    public static void main(String[] args) {
        StackMethods obj = new StackMethods();

        obj.push(12);
        obj.push(17);

        obj.display();

        obj.pop();
        obj.display();

        System.out.println("Peek = " + obj.peek());
    }
}

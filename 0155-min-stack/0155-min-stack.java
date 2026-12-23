class MinStack {

    public class Node {
        int data;
        int min;
        Node next;

        public Node(int data) {
            this.data = data;
            this.min = data;
            this.next = null;
        }
    }

    public Node head = null;

    public MinStack() {

    }

    public void push(int value) {
        Node newNode = new Node(value);

        if(head == null) {
            head = newNode;
        }
        else {
            newNode.min = Math.min(value, head.min);
            newNode.next = head;
            head = newNode;
        }
    }

    public void pop() {
        head = head.next;
    }

    public int top() {
        return head.data;
    }

    public int getMin() {
        return head.min;
    }
}
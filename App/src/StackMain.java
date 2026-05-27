
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList<T> {

    Node<T> head;

    public void add(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    // Pop first element
    public T pop() {

        if (head == null) {
            return null;
        }

        T data = head.data;
        head = head.next;

        return data;
    }

    // Peek first element
    public T peek() {

        if (head == null) {
            return null;
        }

        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void printList() {

        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}

class Stack<T> {

    LinkedList<T> linkedList = new LinkedList<>();

    public void push(T data) {
        linkedList.add(data);
    }

    public T pop() {
        return linkedList.pop();
    }

    public T peek() {
        return linkedList.peek();
    }

    public boolean isEmpty() {
        return linkedList.isEmpty();
    }

    public void printStack() {
        linkedList.printList();
    }
}
public class StackMain {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(70);
        stack.push(30);
        stack.push(56);

        System.out.println("Stack:");
        stack.printStack();

        System.out.println("Peek Element: " + stack.peek());

        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
    }
}
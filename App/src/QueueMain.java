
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
    Node<T> tail;

    public void append(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Remove first element
    public T pop() {

        if (head == null) {
            return null;
        }

        T data = head.data;
        head = head.next;

        return data;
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
//class Stack<T> {
//
//    LinkedList<T> linkedList = new LinkedList<>();
//
//    public void push(T data) {
//        linkedList.add(data);
//    }
//
//    public T pop() {
//        return linkedList.pop();
//    }
//
//    public T peek() {
//        return linkedList.peek();
//    }
//
//    public boolean isEmpty() {
//        return linkedList.isEmpty();
//    }
//
//    public void printStack() {
//        linkedList.printList();
//    }
//}
class Queue<T> {

    LinkedList<T> linkedList = new LinkedList<>();

    public void enqueue(T data) {
        linkedList.append(data);
    }

    public T dequeue() {
        return linkedList.pop();
    }

    public boolean isEmpty() {
        return linkedList.isEmpty();
    }

    public void printQueue() {
        linkedList.printList();
    }
}
public class QueueMain {

    public static void main(String[] args) {

        Queue<Integer> queue = new Queue<>();

        queue.enqueue(56);
        queue.enqueue(30);
        queue.enqueue(70);

        System.out.println("Queue:");
        queue.printQueue();

        System.out.println("Dequeued: " + queue.dequeue());

        System.out.println("Queue after dequeue:");
        queue.printQueue();
    }
}
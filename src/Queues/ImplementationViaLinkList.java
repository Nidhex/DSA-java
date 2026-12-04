
package Queues;

public class ImplementationViaLinkList {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;

    // ADD: Insert element at the rear
    public void add(int data) {

        Node newNode = new Node(data);

        // If queue is empty
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // Connect new node at the end
        tail.next = newNode;
        tail = newNode;
    }

    // REMOVE: Delete element from the front
    public int remove() {

        // If queue is empty
        if (head == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int front = head.data;

        // If only one node exists
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }

        return front;
    }

    // PEEK: Return front element without removing
    public int peek() {

        if (head == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        return head.data;
    }

    // Display queue
    public void display() {

        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        ImplementationViaLinkList q = new ImplementationViaLinkList();

        q.add(10);
        q.add(20);
        q.add(30);

        q.display();

        System.out.println("Removed: " + q.remove());

        q.add(80);

        q.display();

        System.out.println("Front element: " + q.peek());
    }
}

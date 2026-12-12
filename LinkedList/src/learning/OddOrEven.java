package learning;

public class OddOrEven {
    public static boolean isOdd(Node head) {
        if (head == null)
            return true;

        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count % 2 != 0;
    }

    public static boolean isOddUsingPointer(Node head) {
        if (head == null)
            return false;

        Node temp = head;
        while (temp != null && temp.next  != null)
            temp = temp.next.next;

        return temp != null;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Is the linked list odd? " + isOdd(head));
        System.out.println("Is the linked list odd (using pointer)? " + isOddUsingPointer(head));
    }
}

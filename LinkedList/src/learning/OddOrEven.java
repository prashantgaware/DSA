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

    /**
     * Checks if the linked list has an odd number of nodes using a two-pointer technique.
     * @param head The head of the linked list.
     * @return true if the linked list has an odd number of nodes, false otherwise.
     * Approach:
     *   * 1. Initialize a temporary pointer to the head of the linked list.
     *   * 2. Traverse the linked list using the temporary pointer, moving two nodes at a time.
     *   * 3. If the temporary pointer reaches the end of the list (null), the list has an even number of nodes, and we return false.
     *   * 4. If the temporary pointer reaches a node whose next is null, the list has an odd number of nodes, and we return true.
     * Time Complexity: O(n), where n is the number of nodes in the linked list.
     * Space Complexity: O(1), as we are using a constant amount of space for the temporary pointer.
     */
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

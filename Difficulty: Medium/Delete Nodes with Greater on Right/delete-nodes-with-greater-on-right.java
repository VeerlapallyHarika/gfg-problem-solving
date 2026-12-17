/* Structure of linked list node
class Node {

    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    Node compute(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        head = reverse(head);
        Node curr = head;
        int max = curr.data;
        while (curr != null && curr.next != null) {
            if (curr.next.data < max) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
                max = curr.data;
            }
        }
        return reverse(head);
    }

    private Node reverse(Node head) {
        Node curr = head, prev = null;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
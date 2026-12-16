/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node inPlace(Node root) {
        if (root == null || root.next == null || root.next.next == null) {
            return root;
        }

        Node slow = root;
        Node fast = root;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node second = slow.next;
        slow.next = null;

        Node prev = null;
        Node curr = second;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node first = root;
        second = prev;
        while (second != null) {
            Node next1 = first.next;
            Node next2 = second.next;
            first.next = second;
            second.next = next1;
            first = next1;
            second = next2;
        }

        return root;
    }
}
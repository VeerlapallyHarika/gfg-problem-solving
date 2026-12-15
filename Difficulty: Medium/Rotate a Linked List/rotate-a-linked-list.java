/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    public Node rotate(Node head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        Node curr = head;
        int len = 1;
        while (curr.next != null) {
            curr = curr.next;
            len++;
        }
        k = k % len;
        if (k == 0) return head;
        curr.next = head;
        Node newcurr = head;
        for (int i = 1; i < k; i++) {
            newcurr = newcurr.next;
        }
        Node newhead = newcurr.next;
        newcurr.next = null;
        return newhead;
    }
}
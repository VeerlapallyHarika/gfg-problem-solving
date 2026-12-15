/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node reverseKGroup(Node head, int k) {
        // code here
        if (head == null || k <= 1) return head;
        Node dummy = new Node(0);
        dummy.next = head;
        Node prevGroup = dummy;
        while (prevGroup.next != null) {
            Node groupStart = prevGroup.next;
            Node curr = groupStart;
            Node prev = null;
            int count = 0;
            while (curr != null && count < k) {
                Node next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
                count++;
            }
            prevGroup.next = prev;
            groupStart.next = curr;
            prevGroup = groupStart;
        }
        return dummy.next;        
    }
}
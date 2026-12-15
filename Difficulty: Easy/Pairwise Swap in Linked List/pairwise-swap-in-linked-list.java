/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};*/

class Solution {
    public Node pairwiseSwap(Node head) {
        // code here
        Node dummy=new Node(0);
        dummy.next=head;
        Node prev=dummy;
        while(prev.next!=null && prev.next.next!=null){
            Node first=prev.next, second=first.next;
            first.next=second.next;
            second.next=first;
            prev.next=second;
            prev=first;
        }
        return dummy.next;
    }
}
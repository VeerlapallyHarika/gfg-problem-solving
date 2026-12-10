/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        Node slow=head,fast=head;
        for(int i=0;i<k;i++){
            if(fast==null) return -1;
            fast=fast.next;
        }
        if(fast==null) return slow.data;
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        return slow.data;
    }
}
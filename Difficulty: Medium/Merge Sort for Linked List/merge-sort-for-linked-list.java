/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} */

class Solution {
    public Node mergeSort(Node head) {
        // code here
        if(head==null || head.next==null) return head;
               Node slow=head;
               Node fast=head.next;
               while(fast!=null && fast.next!=null){
                slow=slow.next;
                fast=fast.next.next;
               }
               Node second=slow.next;
               slow.next=null;
               Node left=mergeSort(head);
               Node right=mergeSort(second);
               return merge(left,right);
            }
    private Node merge(Node l1, Node l2){
                Node dummy=new Node(0);
                Node curr=dummy;
                while(l1!=null && l2!=null){
                    if(l1.data<=l2.data){
                        curr.next=l1;
                        l1=l1.next;
                    }
                    else{
                        curr.next=l2;
                        l2=l2.next;
                    }
                    curr=curr.next;
                    if(l1!=null) curr.next=l1;
                    if(l2!=null) curr.next=l2;
                }
                return dummy.next;
    }
}
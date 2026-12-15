/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node mergeKLists(Node[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.data, b.data));
        for (Node node : arr) {
            if (node != null) {
                pq.offer(node);
            }
        }
        Node dummy = new Node(0);
        Node curr = dummy;
        while (!pq.isEmpty()) {
            Node node = pq.poll();
            curr.next = node;
            curr = curr.next;
            if (node.next != null) {
                pq.offer(node.next);
            }
        }
        return dummy.next;
    }
}
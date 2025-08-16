public class ReverseLinkedList {
    static class ListNode { int val; ListNode next; ListNode(int v){val=v;} }
    public ListNode reverseList(ListNode head) {
        ListNode prev=null, cur=head;
        while (cur!=null) { ListNode nxt=cur.next; cur.next=prev; prev=cur; cur=nxt; }
        return prev;
    }
}

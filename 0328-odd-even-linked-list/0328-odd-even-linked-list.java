class Solution {
    public ListNode oddEvenList(ListNode head) {
         if (head == null || head.next == null) return head;
        ListNode o=new ListNode (0);
        ListNode e=new ListNode (1);
        ListNode odd=o;
        ListNode even=e;
        ListNode temp= head;
        while(temp!=null ){
           
            odd.next=temp;
            odd=odd.next;
            temp=temp.next;
            
if(temp==null) break;
            even.next=temp;
            even=even.next;
            temp = temp.next; 
        
            
        }
        even.next=null;
        odd.next=e.next;
        return o.next;
        

    }
}
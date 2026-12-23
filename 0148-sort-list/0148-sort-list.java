class Solution {
    public ListNode merge(ListNode l1,ListNode l2){
        ListNode p1=l1;
        ListNode p2=l2;
        ListNode fake=new ListNode(0);
        ListNode f1=fake;
        while(p1!=null && p2!=null){
            if(p1.val<p2.val){
                f1.next=p1;
                f1=f1.next;
                p1=p1.next;
            }
            else{
                f1.next=p2;
                f1=f1.next;
                p2=p2.next;
            }
        }
        if(p1!=null){
            f1.next=p1;
        }
        if(p2!=null){
            f1.next=p2;
        }

return fake.next;

    }
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null)  return head;
        ListNode prev=null,f=head,s=head;
        while (f!=null && f.next!=null){
            prev=s;
            s=s.next;
            f=f.next.next;
           
        }
        prev.next=null;
        ListNode l1=sortList(head);
        ListNode l2=sortList(s);
         return merge(l1, l2);
    }
}
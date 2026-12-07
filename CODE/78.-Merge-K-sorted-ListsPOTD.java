/*Definition for singly Linked List
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
*/

class Solution {
    public ListNode mergeKSortedLists(List<ListNode> heads) {
        ArrayList<Integer> list=new ArrayList<>();
        int n=heads.size();
        for(int i=0;i<n;i++){
            ListNode temp=heads.get(i);
            while(temp!=null){
                list.add(temp.val);
                temp=temp.next;
            }
        }
        Collections.sort(list);
        ListNode head=new ListNode(0);
        ListNode temp=head;
        int p=list.size();
        for(int i=0;i<p;i++){
            temp.next=new ListNode(list.get(i));
            temp=temp.next;
        }
        return head.next;
    }
}
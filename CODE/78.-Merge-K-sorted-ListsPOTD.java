List<ListNode> heads) {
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
package Linked_List;
class Node{
    int data;
    Node next;
    Node(int val){
        this.data=val;
        this.next=null;
    }
}
class circular_linked_list{
    public boolean has_cycle(Node head){
        Node slow=head;
        Node fast=head;
        if(head==null || head.next==null){
            return false;
        }
        while(slow!=null && fast!=null && fast.next!=null){

        }

        boolean True;
        return true;
    }
    public static void main(String args[]){

    }
}
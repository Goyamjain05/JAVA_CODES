package Linked_List.insert;

/*
✅ Interview-Ready Summary
Problem:

I implemented a function to insert a node at the head of a linked list in Java, but the head node was not updating in the main function. Even though I passed the head to the method, the linked list remained unchanged.

Why It Happened (Core Reason):

Java is strictly pass-by-value, even for objects.

When I passed head to the method, Java passed a copy of the reference, not the actual head variable.

Inside the method, when I reassigned head = new_node, I only changed the local copy, not the caller’s head.

Therefore, the real head in main never got updated.

Correct Solution:

To update the actual head, the method must return the new head and the caller must assign it.

static Node insertAtHead(int data, Node head) {
    Node newNode = new Node(data);
    newNode.next = head;
    return newNode;
}


And in main:

head = insertAtHead(69, head);

Final Understanding:

You cannot change which object a caller variable refers to from inside a method, because Java passes references by value.

But you can return the updated reference and let the caller update its own variable


*/
 /*

 One-line takeaway for interview:

“In Java, you cannot modify the caller’s reference variable inside a method because Java is pass-by-value. So operations that change the head of a linked list must return the new head.




  */
class Node{
    int data;
    Node next;
    Node(int new_data){
        this.data=new_data;
        this.next=null;
    }
}
class insert_at_head{
    static Node insert_at_head(int new_node_data , Node head){
        Node new_node=new Node(new_node_data);
        new_node.next=head;
        //new_node=head;
        return new_node;
    }
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head=insert_at_head(69,head);
        while(head!=null){
            System.out.print(head.data+" ");
            head=head.next;
        }
        System.out.println("Null");

    }
}
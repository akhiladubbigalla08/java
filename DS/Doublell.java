class Node{
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data=data;
        prev=null;
        next=null;
    }
}
class dllmethods{                            
    
    Node head;
    void insertAtEnd(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;
    }
    void insertAtBegin(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    void insertAtPos(int pos,int data){
        if(pos==1){
            insertAtBegin(data);
            return;
        }
        Node newNode=new Node(data);
        Node temp=head;
        for(int i=1;i<pos-1&&temp!=null;i++){
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("invalid");
            return;
        }
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next=newNode;
        if(newNode.next!=null)
        newNode.next.prev=newNode;
    }
    void deleteAtEnd(int data){
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.prev.next=null;
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            
            temp=temp.next;
        }}
        void reverse(){
        
        Node temp=head;
        while(temp.next!=null){
           // System.out.print(temp.data+" ");
            temp=temp.next;
    }
    while(temp!=null){
        System.out.print(temp.data+" ");
        temp=temp.prev;
    }
}
    }
public class Doublell {
    public static void main(String[] args) {
        dllmethods obj=new dllmethods();
         obj.insertAtEnd(10);
        obj.insertAtEnd(20);
        obj.insertAtEnd(30);
        obj.insertAtEnd(40);
        obj.insertAtBegin(1);
        obj.insertAtPos(1,12 );
        // displaying the doubly linked list
        System.out.println("Doubly Linked List:");
        obj.display();
        System.out.println();
        System.out.println("back:");
        obj.reverse();
        obj.deleteAtEnd( 40);
    }
}

    
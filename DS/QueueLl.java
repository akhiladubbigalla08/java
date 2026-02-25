class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}
class queuemethods{
    Node front,rear;
    void enqueue(int data){
        Node newNode=new Node(data);
        if(front==null){
            front=rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }

int peek(){
    return front.data;
}
int pop(){
    int val=front.data;
    front=front.next;
    return val;
}
void display(){
    Node temp=front;
    while(temp!=null){
        System.out.println(temp.data+" ");
        temp=temp.next;
    }
}
}
public class QueueLl {
    public static void main(String[] args) {
        queuemethods obj=new queuemethods();
        obj.enqueue(10);
        obj.enqueue(20);
        obj.display();
        System.out.println("peek"+obj.peek());
        System.out.println("pop"+obj.pop());
        obj.display();

    }
    
}

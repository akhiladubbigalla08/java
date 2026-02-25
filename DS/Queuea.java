class Queueop{
    int[] queue;
    int size;
    int front;
    int rear;
    Queueop(int size){
        this.size=size;
        queue=new int[size];
         front=-1;
         rear=-1;
    }
    void enqueue(int data){  //O(1) 1 unit of time
        if(IsFull()){
            System.out.println("queue is overflow");
            return;
        }
        
    if(front==-1){
        front++;
    }
    queue[++rear]=data;
    }
     int dequeue(){   //O(1) //we give int deueue so we have to give s.o.p(exit())
        if(Empty()){
            System.out.println("queue underflow");
            System.exit(0);
        }
        return queue[front++];
    }
    boolean Empty(){
        return rear==-1;
    }
    boolean IsFull(){
        return rear==size-1;
    }
    int peek(){  //O(1)
        return queue[front];
    }

    void display(){   //O(n)
        
        for(int i=front;i<=rear;i++){
            System.out.println(queue[i]+" ");
        }
    }
}
public class Queuearr {
    public static void main(String[] args) {
        Queueop obj=new Queueop(5);
   /*  obj.enqueue(10);
    obj.enqueue(20);
     obj.enqueue(70);
    obj.enqueue(60);
     obj.enqueue(50);*/
  
    obj.display();
    System.out.println(obj.dequeue()+"deueue");
    System.out.println(obj.peek()+" peek");
}
}
class Stack{
    int[] stack;
    int top;
    int size;
    Stack(int size){
        this.size=size;
        stack=new int[size];
        top=-1;
    }
    void push(int data){
        if(top==size){
            System.out.println("stack full");
            return;
        }
        stack[++top]=data;
    }
    int peek(){
        return stack[top];
    }
    int pop(){
        return stack[top--];
    }
    void display(){
        
        if(top==-1){
            System.out.println("empty");
        }
        for(int i=top;i>=0;i--){
            System.out.println(stack[i]);
        }

    }
}
public class stackop {
    public static void main(String[] args) {
        Stack obj=new Stack(5);
        obj.push(8);
        obj.push(9);
        obj.push(10);
        obj.push(11);
        obj.display();
        System.out.println("peek"+obj.peek());
        System.out.println("pop"+obj.pop());
        obj.display();
     }
}

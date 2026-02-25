class stack{
    char[] arr;
    int top;
   stack(int size){
    arr=new char[size];
    top=-1;
   }

    void push(char ch){
        arr[++top]=ch;
    }
}

public class reverseStack {
    public static void main(String[] args) {
        String str ="hello";
        int n=str.length();
        stack obj=new stack(n);
        for(int i=0;i<n;i++)
            obj.push(str.charAt(i));
        StringBuffer sb=new StringBuffer();
        for(int i=obj.top;i>=0;i--)
            sb.append(obj.arr[i]);
        System.out.println(sb.toString());
        
    }
    
}

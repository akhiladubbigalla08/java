interface Add{//functional interface
    int sum(int a,int b);
}

public class Lamda {
//funtional interface -contains only one abstract method
    public static void main(String[] args) {
        Add obj=(a,b)-> a+b;

        System.out.println(obj.sum(3,4));
        
    }
}

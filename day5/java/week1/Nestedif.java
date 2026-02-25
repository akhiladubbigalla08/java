public class Nestedif {
    public static void main(String[] args) {

        int a = 32;
        int b = 67;
        int c = 90;

        if (c > b) {
            if (c > a) {
                System.out.println("c is larger");
            } else {
                System.out.println("a is larger");
            }
        } else {
            System.out.println("b is larger");
        }
    }
}



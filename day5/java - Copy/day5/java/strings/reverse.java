import java.util.Arrays;
import java.util.*;

public class reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char[] s=new char[n];
        for(int i=0;i<s.length;i++)
            s[i]=sc.next().charAt(0);


        //char[] s = {'h','e','l','l','o'};
        // char[] s = {'H','a','n','n','a','h'};

        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }

        System.out.println(Arrays.toString(s));
    }
}



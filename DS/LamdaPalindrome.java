interface InnerLamdaPalindrome {
        boolean check(String a);
    
}

public class LamdaPalindrome {
    public static void main(String[] args) {
        InnerLamdaPalindrome obj=a->{
            String[] arr=a.split("");
            for(int i=0;i<arr.length/2;i++){
            if(!arr[i].equals(arr[arr.length-1-i])){
                return false;
            }
            
            }
        return true;
        
    };
    System.out.println(obj.check("madam"));
}
}

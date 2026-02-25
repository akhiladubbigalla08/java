import java.util.*;
class revv {
    public static void  main (String[] args){
        Scanner sc=new Scanner(System.in);
        
        String s=sc.nextLine();
        String[] words=s.trim().split("\\S+");
        for(int i=words.length-1;i>=0;i--){
               System.out.print(words[i]+" ");
        
     
    }
    }
}
    
/*String str=sc.nextLine();
String first_part="",second="";
for(int i=0;i<str.length();i++){
    if(str.charAt(i))!=' '){
        second+=str.charAt(i);
    }
    else{
        first_part=second+" "+first_part;
        second="";
    }
    }
    System.out.println(second+" "+first_part);*/

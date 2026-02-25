import java.io.*;
public class stringbuffer {
    
    public static void main(String[] args) {
        String str="akhila";
        StringBuffer sb=new StringBuffer(str);
        sb.insert(1,"hi");
       // System.out.println(sb);
        //System.out.println(sb.capacity());
        //System.out.println(sb.length());
        //System.out.println(sb.replace(0,6,"abcedee")); //0 to 2 indexes replace we can place any word 
        //System.out.println(sb.delete(0,2)); //1,1 delete last index is deleted
        //System.out.println(sb.reverse());
        //sb.setCharAt(0,'A');
       
        System.out.println(sb.toString());
       sb.append("end"); 
      
    
}
}

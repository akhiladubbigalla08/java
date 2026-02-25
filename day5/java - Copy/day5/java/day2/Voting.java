import java.util.*;
public class Voting{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       
        
        int party_x=0,party_y=0,party_z=0;
       
        while(true){
            System.out.println("Enter your age:");
            int age=sc.nextInt();
             int e=sc.nextInt();
            
            if(age==-1){
                System.out.println("done");
                break;
            }
           if(age<18){
                System.out.println("not eligible for vote");
                continue;
            }
        
            System.out.println("1.party:x");
            System.out.println("2.party:y");
            System.out.println("3.party:z");

            switch(e){
                case 1:
                   party_x++;
                    break;
                case 2:
                    party_y++;
                    break;
                case 3:
                    party_z++;
                    break;
                    
            }

        }
        if(party_x>party_y && party_x>party_z)
            System.out.println("x wins");
    
        else if(party_y>party_z)
            System.out.println("y wins");
        
         else
            System.out.println("z wins");
    }
}


            

        
    
    
    

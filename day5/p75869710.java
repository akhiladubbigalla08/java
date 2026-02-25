public class p75869710 {
    public static void main(String[] args) {    /*if sample o/p=num=5 */
        int n=7,even=7,odd=5;
        for(int i=0;i<n;i++){
            if(i%2==0){
                System.out.print(even+" ");
                even++;
            }
            else{
                System.out.print(odd+" ");
                odd++;
            }
        }
    }
    
}

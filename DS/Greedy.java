// start time
// end time
// you must select the maximum number of non-overlapping actiities */
import java.util.*;
class Activities{
    int start,end;
    Activities(int start,int end){
        this.start=start;
        this.end=end;
    }
}
public class Greedy {
    public static void main(String[] args) {
        int start[]={1,3,0,5,8,5};
        int end[]={9,5,8,7,2,1};
        int n=start.length;
        Activities[] obj=new Activities[start.length];
        for(int i=0;i<n;i++){
            obj[i]=new Activities(start[i],end[i]);
        }
        for(int i=0;i<n;i++){
            System.out.println(obj[i].start+" "+obj[i].end);
        }
        Arrays.sort(obj,(s,e)->s.end - e.end);
        System.out.println("after sorting start will be ");
        for(int i=0;i<n;i++){
            System.out.print(obj[i].start+" ");
        }
        System.out.println();
        System.out.println("after sorting end will be ");
        for(int i=0;i<n;i++){
            System.out.print(obj[i].end+" ");
        }
        int count=1;
        int lastend=obj[0].end;
        for(int i=1;i<n;i++){
            if(start[i]>=lastend)
                count++;
            lastend=obj[i].end;
}

            System.out.println();
            System.out.println(count);
        }
    }
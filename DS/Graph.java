  class Node{
    int size;
    int arr[][];
    Node(int size){
        this.size=size;
        arr=new int[size][size];
    }
    void addedge(int i,int j){//O(1)
        arr[i][j]=1;
        arr[j][i]=1;
    }
    //dfs
    void dfs(int start){//O(v^2)
        boolean[] visited=new boolean[size];
        dfs_traverse(start,visited);//method call
    }
    void dfs_traverse(int start,boolean[] visited){ //method definition
        visited[start]=true;
        System.out.print("visited:"+start+" ");
        for(int i=0;i<size;i++){
            if(arr[start][i]==1 && !visited[i]){
                dfs_traverse(i, visited);
            }
        }
    }
    void BFS(int start){//O(v^2)
        boolean[] visited=new boolean[size];
        int[] arr1=new int[size];
        int front=0,rear=0;
        visited[start]=true;
        arr1[rear++]=start;
        while(front<rear){
            int node=arr1[front++];
            System.out.print(node+" ");
            for(int i=0;i<size;i++){
                if(arr[node][i]==1 && !visited[i]){
                    visited[i]=true;
                    arr1[rear++]=i;
                }
            }

        }
    }
public class Graph {
    public static void main(String[] args) {
        Node obj=new Node(5);
        obj.addedge(0, 1);
        obj.addedge(0, 2);
         obj.addedge(1, 3);
        obj.addedge(2, 4);
        obj.dfs(0);
        obj.BFS(0);

    }
}
  }
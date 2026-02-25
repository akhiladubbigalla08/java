class Graph_Link {
    
    class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
    }

    int size;
    Node[] arr;

    Graph_Link(int size){
        this.size = size;
        arr = new Node[size];
    }

    // Add edge (Undirected Graph)
    void addedge(int u,int v){   //O(n)
        Node newnode = new Node(v);
        newnode.next = arr[u];
        arr[u] = newnode;

        newnode = new Node(u);
        newnode.next = arr[v];
        arr[v] = newnode;
    }

    // DFS
    void dfs(int start){  //O(V+E)
        boolean[] visited = new boolean[size];
        dfs_traverse(start, visited);
    }

    void dfs_traverse(int start, boolean[] visited){
        visited[start] = true;
        System.out.print(start + " ");

        Node temp = arr[start];
        while(temp != null){
            if(!visited[temp.data]){
                dfs_traverse(temp.data, visited);
            }
            temp = temp.next; 
        }
    }

    // BFS
    void bfs(int start){  //O(V+E)
        boolean[] visited = new boolean[size];
        int[] queue = new int[size];
        int front = 0, rear = 0;

        visited[start] = true;
        queue[rear++] = start;

        while(front < rear){
            int node = queue[front++];
            System.out.print(node + " ");

            Node temp = arr[node];
            while(temp != null){
                if(!visited[temp.data]){
                    visited[temp.data] = true;
                    queue[rear++] = temp.data;
                }
                temp = temp.next;
            }
        }
    }
}

public class Graph_LL{
    public static void main(String[] args) {
        Graph_Link obj = new Graph_Link(5);
        obj.addedge(0, 1);
        obj.addedge(0, 2);
        obj.addedge(1, 3);
        obj.addedge(2, 4);

        System.out.println("DFS:");
        obj.dfs(0);

        System.out.println("\nBFS:");
        obj.bfs(0);
    }
}

class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
    }
}
class Root_methods{
    Node root;
    void insert(int data){
        root=insertdata(root,data);
    }
    Node insertdata(Node root,int data){ //O(n)
        if(root==null)
            return new Node(data);
        if(root.left==null){
            root.left=insertdata(root.left,data);
        }
        else{
            root.right=insertdata(root.right,data);
        }
        return root;
    }
    void inorder(Node root){ //O(n)
        if(root==null)                   //in inorder if only 3 nodes means it will give corectly if five is there so jfirst it pprint left and root and rights left in place of right..
            return;
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    
    void preorder(Node root){//O(n)
      
        if(root==null)
            return;
        
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    void postorder(Node root){ //O(n)
        if(root==null)
            return;
    postorder(root.left);
    postorder(root.right);
    System.out.println(root.data);
    }
    boolean search(Node root,int key){ //O(n)
       if(root==null)
        return false;
    if(root.data==key)
        return true;
    boolean left=search(root.left,key);
    if(left)
        return  true;
    return search(root.right,key);
    }
    }

public class binary_tree {
    public static void main(String[] args) {
        Root_methods obj=new Root_methods();
        obj.insert(10);
        obj.insert(20);
        obj.insert(30);
        obj.insert(40);
        obj.insert(50);
        obj.inorder(obj.root);
        obj.preorder(obj.root);
        obj.postorder(obj.root);
       System.out.println("search "+ obj.search(obj.root,80));
    }
    
}

class Node{
    Node left, right;
    int data;

    Node(int data){
        this.data = data;
    }
}

class Root_met{
    Node root;

    Node insert(Node root, int data){
        if(root == null){
            return new Node(data);
        }

        if(data < root.data){
            root.left = insert(root.left, data);
        }
        else if(data > root.data){
            root.right = insert(root.right, data);
        }

        return root;
    }

    void inorder(Node root){
        if(root == null)
            return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    void preorder(Node root){
        if(root == null)
            return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    void postorder(Node root){
        if(root == null)
            return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    boolean search(Node root, int key){
        if(root == null)
            return false;

        if(key == root.data)
            return true;
        else if(key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }
}

public class Binary_search {
    public static void main(String[] args) {
        Root_met obj = new Root_met();

        obj.root = obj.insert(obj.root, 50);
         obj.insert(obj.root, 20);
       obj.insert(obj.root, 30);

        System.out.println("Inorder:");
        obj.inorder(obj.root);

        System.out.println("\nPreorder:");
        obj.preorder(obj.root);

        System.out.println("\nPostorder:");
        obj.postorder(obj.root);

        System.out.println("\nSearch 30:");
        System.out.println(obj.search(obj.root, 30));
    }
}

import java.util.ArrayList;

public class BST {
    public class node{
        int data;
        node left;
        node right;

        node(int data){
            this.data = data;
        }
    }

    public static node insert(node root, int val){
        if(root==null){
           // root = new node(val);
            return root;
        }

        if(root.data>val){
            //left subtree
            insert(root.left, val);
        }else{
            insert(root.right, val);
        }
        return root;
    }

    public static boolean search(node root, int key){
        if(root==null){
            return false;
        }

        if(root.data==key){
            return true;
        }

        if(root.data>key){
            return search(root.left, key);
        }
        else{
            return search(root.right, key);
        }
    }

    public static node findinordersuccessor(node root){
        while(root.left != null){
            root= root.left;
        }
        return root;
    }
    public static node delete(node root, int val){
        if(root.data<val){
            root.right = delete(root.right, val);
        }
        else if(root.data>val){
            root.left = delete(root.left, val);
        }
        else{
            //case 1 - leaf node
            if(root.left == null && root.right == null){
                return null;
            }

            //case 2 single child
            if(root.left == null){
                return root.right;
            }

            else if(root.right==null){
                return root.left;
            }

            //case 3 both children
            node IS = findinordersuccessor(root.right);
            root.data = IS.data;
            root.right= delete(root.right, IS.data);
        }
        return root;
    }

    public static void printinrange(node root, int k1, int k2){
        if(root==null){
            return;
        }
        if(root.data >= k1 && root.data <=k2){
            printinrange(root.left, k1, k2);
            System.out.println(root.data+" ");
            printinrange(root, k1, k2);
        }
        else if(root.data <k1 ){
            printinrange(root.left, k1, k2);
        }
        else{
            printinrange(root.right, k1, k2);
        }

    }
    public static void printpath(ArrayList<Integer>path){
        for(int i=0;i<path.size();i++){
            System.out.println(path.get(i)+"->");
        }
        System.out.println();
    }

    public static void printroot2leaf(node root, ArrayList<Integer> path){
        if(root == null){
            return;
        }
        path.add(root.data);

        if(root.left == null && root.right == null){
            printpath(path);
        }
        printroot2leaf(root.left, path);
        printroot2leaf(root.right, path);
        path.remove(path.size()-1);
    }

    public static boolean isValidBST(node root, node min, node max){
        if(root == null){
            return true;
        }

        if(min!=null && root.data<=min.data){
            return false;
        }
        else if(max!=null && root.data >=max.data){
            return false;
        }

        return isValidBST(root.left, min, root)
                 && isValidBST(root.right, root, max);
    }

    //mirror a bst 
    public static node createmirror(node root){
        if(root==null){
            return null;
        }

        node leftmirror = createmirror(root.left);
        node rightmirror = createmirror(root.right);

        root.left = rightmirror;
        root.right = leftmirror;
        return root;
    }

    public static void preorder(node root){
        if(root==null){
            return;
        }

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    //Balanced Bst
    

    public static void main(String[] args) {
      int values[] = {5,1,3,4,2,7};  
      node root = null;

      for(int i = 0;i<values.length;i++){
        root = insert(root, values[i]);
      }

      //inorder(root);
    }
}

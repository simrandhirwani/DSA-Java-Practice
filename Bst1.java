import java.util.ArrayList;

public class Bst1 {
    static class node{
        int data;
        node left;
        node right;

        node(int data){
            this.data = data;
            this.left = this.right = null;
        }
    }

    public static void preorder(node root){
        if(root==null){
            return;
        }

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    // public static node createBST(int arr[], int st, int end){
    //     if(st>end){
    //         return null;
    //     }
    //     int mid = (st+end)/2;
    //     node root = new node(arr[mid]);
    //     root.left = createBST(arr, st, mid-1);
    //     root.right = createBST(arr, mid+1, end);
    //     return root;

    // }

    //convert bst to balanced bst

    public static void getinorder(node root, ArrayList<Integer> inorder){
        if(root==null){
            return;
        }

        getinorder(root, inorder);
        inorder.add(root.data);
        getinorder(root.right, inorder);
    }

    public static node createBST(ArrayList<Integer>inorder, int st, int end){
        if(st>end){
            return null;
        }
        int mid = (st+end)/2;
        node root = new node(inorder.get(mid));
        root.left = createBST(inorder, st, mid-1);
        root.right = createBST(inorder, mid+1, end);
        return root;
    }

    public static node balancedbst(node root){
        //inorder sequence
        ArrayList<Integer> inorder = new ArrayList<>();
        getinorder(root, inorder);

        //sorted inorder balanced bst
        root = createBST(inorder, 0, inorder.size()-1);
        return root;
    }
    public static void main(String[] args) {
        int arr[]={3,5,6,8,10,11,12};

    }
}

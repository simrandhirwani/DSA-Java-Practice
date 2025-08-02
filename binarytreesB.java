import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import org.w3c.dom.Node;

public class binarytreesB {
     static class node{
        int data;
        node left;
        node right;

        node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static boolean isidentical(node node, node subroot){
        if(node ==null && subroot==null){
            return true;
        }
        else if(node == null || subroot== null || node.data != subroot.data){
            return false;
        }
        if(!isidentical(node.left, subroot.left)){
            return false;
        }
        if(!isidentical(node.right, subroot.right)){
            return false;
        }
        return true;
    }
    public static boolean issubstree(node root,node subroot){
        if(root == null){
            return false;
        }
        if(root.data == subroot.data){
            if(isidentical(root,subroot)){
                return true;
            }
        }
        boolean leftans = issubstree(root.left, subroot);
        boolean rightans = issubstree(root.right, subroot);

        return leftans || rightans;

    }

    static class info{
        node node;
        int hd;

        public info(node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topview(node root){
        //level order
        Queue<info> q = new LinkedList<>();
        HashMap<Integer,node> map = new HashMap<>();
        
        int min = 0, max = 0;
        q.add(new info(root, 0));
        q.add(null);

        while(!q.isEmpty()){
            info curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }
            else{

            if(!map.containsKey(curr.hd)){
                //first time hd is occuring
                map.put(curr.hd, curr.node);
            }

            if(curr.node.left!=null){
                q.add(new info(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            }

             if(curr.node.right!=null){
                q.add(new info(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);
            }
        }
        }

        for(int i = min ;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }

    public static void Klevel(node root, int level, int k){
        if(root==null){
            return;
        }

        if(level==k){
            System.out.println(root.data+" ");
            return;
        }

        Klevel(root.left,level+1,k);
        Klevel(root.right,level+1,k);
    }

    // public static boolean getpath(node root, int n, ArrayList<Node>path){

    //     if(root==null){
    //         return false;
    //     }
    //     path.add(root);

    //     if(root.data==n){
    //         return true;
    //     }

    //     boolean leftfound = getpath(root.left, n, path);
    //     boolean rightfound = getpath(root.right, n, path);

    //     if(leftfound || rightfound){
    //         return true;
    //     }

    //     path.remove(path.size()-1);
    //     return false;


    // }
    // public static node lca(node root,int n1,int n2){
    //     ArrayList<Integer>path1 = new ArrayList<>();
    //     ArrayList<Integer>path2 = new ArrayList<>();

    //     getpath(root,n1,path1);
    //     getpath(root,n2,path2);

    //     ///last common ancestor
    //     int i = 0;
    //     for(;i<path1.size() && i<path2.size();i++){
    //         if(path1.get(i) != path2.get(i)){
    //             break;
    //         }
    //     }

    //     //last equal node -> i-1th
    //     node lca = path1.get(i-1);
    // }

    public static int kancestor(node root, int n, int k){
        if(root.data==n){
            return 0;
        }

        int leftdist = kancestor(root.left, n, k);
        int rightdist = kancestor(root.right, n, k);

        if(leftdist== -1 && rightdist==-1){
            return -1;
        }

        int max = Math.max(leftdist,rightdist);
        if(max+1==k){
            System.out.println(root.data);
        }
        return max+1;
    }

    public static int transform(node root){
        if(root==null){
            return 0;
        }
        int leftchild =  transform(root.left);
        int rightchild = transform(root.right);

        int data = root.data;
        
        root.data = root.left.data+ leftchild + root.right.data + rightchild;
        return data;
    }

    public static void preorder(node root){
        if(root==null){
            return;
        }

        System.out.println(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        node root = new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right= new node(5);
        root.right.left = new node(6);
        root.right.right= new node(7);

        int k = 2;
        Klevel(root,1,k);
        //subtree 
        // node subroot = new node(2);
        // subroot.left = new node(4);
        // subroot.right = new node(5);

        //System.out.println(issubstree(root, subroot));

        // topview(root);
    }
}

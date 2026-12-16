package BinaryTree;
import java .util.*;

public class BinaryTreeD {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
           this .data = data;
           this .left = null;
           this .right = null;



        }
    }
    // public static int height (Node root){
    //     if(root == null){
    //         return 0;

    //     }

    //     int lh = height (root.left);
    //     int rh = height (root.right);
    //    return Math.max(lh,rh)+1;
    // }
    // // public static int Count(Node root){
    // //     if (root == null) {
    // //         return 0;

            
    // //     }

    // //     int leftCount = Count(root.left);
    // //     int rightCount = Count(root.right);

    // //     return leftCount+rightCount +1;
    // // }
    // //      public static int Sum(Node root ){
    // //         if(root == null){
    // //             return 0;

    // //         }
    // //        int  leftSum = Sum (root.left);
    // //        int  rightSum = Sum (root.right);
    // //        return leftSum+rightSum+root.data;

    // //      }
    // public static int Diameter2(Node root){
    //     if(root == null){
    //         return 0;
    //     }

    //     int leftDiam = Diameter2(root.left);
    //     int leftHt= height(root.left);
    //    int rightDiam = Diameter2(root.right);
    //     int rightHt= height(root.right);
    //     int selfDiam = leftHt+rightHt+1;
    //     return Math .max(selfDiam,Math.max(leftDiam,rightDiam));



    // }

    // static  class Info{
    //     int diam;
    //     int ht;

    //     public Info(int diam,int ht){
    //         this.diam = diam;
    //         this.ht = ht;
    //     }
    // }
    // public static Info diameter (Node root){//0(n)
    //     if(root == null){
    //         return new Info(0,0);
    //     }
    //     Info leftInfo = diameter(root.left);
    //     Info rightInfo = diameter(root.right);

    //     int diam = Math.max(Math.max(leftInfo.diam,rightInfo.diam),leftInfo.ht+rightInfo.ht+1);
    //     int ht = Math.max (leftInfo.ht,rightInfo.ht)+1;
    //     return new Info (diam,ht);

    // }
    // public static boolean isIdentical(Node node,Node subRoot){
    //     if(node ==  null && subRoot == null){
    //         return true;
    //     }
    //     else if(node == null|| subRoot == null|| node.data != subRoot.data){
    //         return false;
    //     }

    //     if(!isIdentical( node.left, subRoot.left)){
    //         return false;
    //     } if(!isIdentical(node.right, subRoot.right)){
    //         return false;
    //     }
    //     return true;
    // }
    
    // public  static boolean isSubtree (Node root,Node subRoot){
    //     if(root == null){
    //         return false;
    //     }
    //     if(root.data == subRoot.data){
    //       if ( isIdentical (root,subRoot)){
    //         return true;
    //       }
    //     }
         
       
    //     return isSubtree(root.left, subRoot)||isSubtree(root.right, subRoot);
    // }  
    // // Top view of tree
    static class Info {
        Node node;
        int  hd;

        public Info(Node node,int hd){
            this .node = node;
            this.hd = hd;
        }
    }

    
    public static void topView(Node root){
        if (root == null) {
            return;
        }

        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();
        int min = 0, max = 0;
        q.add(new Info(root, 0));
        q.add(null);

        while (!q.isEmpty()) {
            Info curr = q.remove();
            if(curr== null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }
            else{
                if (!map.containsKey(curr.hd)) {
                map.put(curr.hd, curr.node);
            }

            if (curr.node.left != null) {
            
                q.add(new Info(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            }
            if (curr.node.right != null) {
                
                q.add(new Info(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);
            }
         }
            
        }

        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
        System.out.println();
    }
    public static void kLevel (Node root,int level,int k){
        if(root == null){
            return ;
        }
        if(level == k){
         System.out.print(root.data + " " );
        }
         kLevel (root.left,level+1,k);
         kLevel (root.right,level+1,k);
    }

public static boolean getPath(Node root,int n,ArrayList<Node> path){
    if(root == null){
        return false;
    }
    path.add(root);
    if (root.data == n){
        return true;

    }

   boolean foundLeft =  getPath(root.left,n,path);
    boolean foundright =  getPath(root.right,n,path);

    if(foundLeft || foundright){
        return true;
    }
    path.remove(path.size()-1);
    return false;

}
    public static Node lca(Node root ,int n1,int n2){// O(n)
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root,n1,path1);
        getPath(root,n2,path2);

        // last common ancestor

        int i = 0;
        for(;i<path1.size() && i<path2.size();i++){
            if(path1.get(i) != path2.get(i)){
                break;
            }
    }

    // last equal node -> i -1th
    Node lca = path1.get(i-1);
    return lca;
    }

    public static Node lca2(Node root,int n2,int n1 ){
        if(root == null || root.data == n1 || root.data == n2){
            return root;
        }

         Node  leftLca =lca2(root.left,n1,n2);
         Node  rightLca =lca2(root.right,n1,n2);

         // left lca = val rightval = null
         if(rightLca == null){
            return leftLca;
         }
         if(leftLca == null){
            return rightLca;
         }

         return  root;
         

    }

    public static int lcaDist(Node root,int n){
        if (root == null) {
            return -1;
            
        }
        if(root.data == n){
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
         int rightDist = lcaDist(root.right, n);

         if(leftDist == -1 & rightDist == -1){
            return -1;
         }
         else if(leftDist == -1){
            return rightDist+1;
         } else{
            return leftDist+1;
         }
    }

    public static int minDistance(Node root,int n1,int n2){
        Node lca  = lca2(root, n1, n2);
       int dist1 = lcaDist (root,n1);
       int dist2 =lcaDist (root,n2);

       return dist1+dist2;

    }

    public static int kAncestor(Node root,int n ,int k){

        if (root == null) {
            return -1;
        }
        if(root.data == n){
            return 0;
        }

        int leftDist = kAncestor(root.left, n, k);
        int rightDist = kAncestor(root.right,n ,k);

        if(leftDist == -1 && rightDist ==-1 ){
            return -1;

        }
        //valid dist
        int max = Math.max (leftDist,rightDist);
        if(max+1 ==k){
            System.out.println(root.data);
        }

        return max+1;
    }

    public static int  transform(Node root){

        if(root == null){
            return 0;
        }
     int leftChild   =  transform(root.left);
     int rightChild   =  transform(root.right);

     int data = root.data;

     int newLeft = root.left == null ? 0: root.left .data;
     int newright = root.right == null ? 0: root.right.data;
     root.data = newLeft+leftChild +newright+rightChild;
      return data;
    }

    public  static void preorder(Node root){
        if(root == null){
        return ;
        }
        System.out.print(root.data +" ");
        preorder (root.left);
        preorder (root.right);

    }
    public static void main(String args[]){
        /**     1
            /    \
          2        3
        /  \      /  \
       4     5   6     7
         */
        Node root = new Node(1);
       root . left = new Node(2);
       root . right = new Node(3);
        root .left.left = new Node(4);
        root.left.right = new Node (5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        transform(root);
        preorder(root);
        //int n = 5,k =  1 ;
       // kAncestor(root, n,k);
       // System.out.println(minDistance(root, n1, n2));
        // System.out.println(lca(root, n1, n2).data);

        // int k = 3;
        // kLevel(root, 1, k);

       // topView(root);
    //     /*


    //        2       
    //     /  \      
    //    4     5
    //      */
    
    //    Node subRoot = new Node(2);
    //    subRoot.left = new Node (4);
    //    //subRoot.right = new Node (5);
    //     System.out.println(isSubtree(root, subRoot));
    } 
}


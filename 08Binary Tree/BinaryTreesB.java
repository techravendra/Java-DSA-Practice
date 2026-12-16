package BinaryTree;

//import java.util.LinkedList;
//import java.util.Queue;

public class BinaryTreesB {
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
    public static int height (Node root){
        if(root == null){
            return 0;

        }

        int lh = height (root.left);
        int rh = height (root.right);
       return Math.max(lh,rh)+1;
    }
    public static int Count(Node root){
        if (root == null) {
            return 0;

            
        }

        int leftCount = Count(root.left);
        int rightCount = Count(root.right);

        return leftCount+rightCount +1;
    }
         public static int Sum(Node root ){
            if(root == null){
                return 0;

            }
           int  leftSum = Sum (root.left);
           int  rightSum = Sum (root.right);
           return leftSum+rightSum+root.data;

         }

//     static class BinaryTree{
//         static int idx = -1;

//         public static Node buildTree(int nodes[]){
//             idx++;
//             if(nodes [idx] == -1){
//                 return null;
//             }else{
//                 Node newNode = new Node(nodes [idx]);
//                 newNode .left = buildTree(nodes);
//                 newNode .right = buildTree(nodes);
//                 return newNode;
//             }

//         }
//         public static void preorder(Node root){
//             if(root == null){
//                 return ;

//             }
//             System.out.print(root.data +" ");
//             preorder(root.left);
//             preorder(root.right);
//         }
//         public static void Inorder(Node root){
//             if(root == null){
//                 return ;

//         }
//         Inorder(root.left);
//         System.out.print(root.data +" ");
//         Inorder(root.right);


//     }
//     public static void postorder(Node root){
//             if(root == null){
//                 return ;

//         }
//         postorder(root.left);
//          postorder(root.right);
//          System.out.print(root.data +" ");
// }
// //level order traversal
// public static void levelorder(Node root ){
//     if(root == null){
//                 return ;

//     }
//     Queue<Node> q = new LinkedList<>();
//     q.add (root);
//     q.add(null);
//     while(!q .isEmpty()){
//         Node currNode = q.remove();
//         if(currNode == null){
//            System.out.println();
//            if(q.isEmpty()){
//             break;
//            } else{
//             q.add (null);
//            }
//         }else{
//             System.out.print(currNode.data+" ");
//             if(currNode.left != null){
//                q.add (currNode.left); 
//             }
//             if(currNode.right != null){
//                q.add (currNode.right); 
//         }
//     }
// }

//     }
// }

    public static void main(String args[]){
        //int nodes []={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
      //  BinaryTree  tree = new BinaryTree();
        //Node root =tree.buildTree(nodes);
       // System .out.println(root.data);
       // tree.preorder(root);
       //tree.Inorder(root);
       // tree.postorder(root);
       //tree.levelorder(root);
       Node root = new Node(1);
       root . left = new Node(2);
       root . right = new Node(3);
        root .left.left = new Node(4);
        root.left.right = new Node (5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
       //System.out.println(height(root));
      //  System.out.println(Count(root));
         System.out.println(Sum(root));

    }
    
    
}

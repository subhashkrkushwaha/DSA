package revition;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BT {

      static class Node{
              int data;
              Node left;
              Node right;
              Node(int data) {
                  this.data = data;
                  this.left = null;
                  this.right = null;
              }
      }
      static int index =-1;
      public static Node buildTre(int[] node){
          index++;
          if(node[index]==-1){
              return null;
          }
          Node newNode = new Node(node[index]);
          newNode.left = buildTre(node);
          newNode.right = buildTre(node);
          return newNode;
    }
    //Level of tree
    public static void levelOrder(Node root){
          if(root == null){
              return;
          }
          Queue<Node> q = new LinkedList<Node>();
          q.add(root);
          q.add(null);
          while(!q.isEmpty()){
              Node currNode=q.remove();
               if(currNode == null){
                   System.out.println();
                   if(q.isEmpty()){
                       break;
                   }else{
                       q.add(null);
                   }
               }else{
                   System.out.print(currNode.data+" ");
                   if(currNode.left != null){
                       q.add(currNode.left);
                   }
                   if(currNode.right != null){
                       q.add(currNode.right);
                   }
               }
          }
    }
    // preOder traversal
    public static void preOder(Node root ){
          if(root==null){
              return;
          }
        System.out.print(root.data+",");
          preOder(root.left);
          preOder(root.right);
    }
    // postOder traversal
    public static void postOder(Node root ){
          if(root==null){
              return;
          }
          postOder(root.left);
          postOder(root.right);
        System.out.print(root.data+",");
    }
    // InOder traversal
    public static void inOder(Node root ){
          if(root==null){
              return;
          }
          preOder(root.left);
        System.out.print(root.data+",");
          preOder(root.right);
    }

    // Count Of Node
    public static int countNode(Node root){
          if (root == null){
              return 0;
          }
          int left = countNode(root.left);
          int right = countNode(root.right);
          return left + right +1;
    }
    public static int sumOfNode(Node root){
          if(root == null){
              return 0;
          }
          return 0;
    }

    public static void main(String[] args){

         int[] node={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
       Node root = buildTre(node);
//        System.out.println("Preorder traversal of binary Tree\n");
//       preOder(root);
//        System.out.println("Postorder traversal of binary Tree\n");
//       postOder(root);
//       System.out.println("Inorder traversal of binary Tree\n");
//       inOder(root);

//         levelOrder(root);
        System.out.println(countNode(root));
    }
}

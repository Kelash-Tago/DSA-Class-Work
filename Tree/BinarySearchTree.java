class BinarySearchTree{
    public static void main(String[] args) {
        BST tree=new BST();
        tree.root=tree.insert(tree.root,7);
        tree.root=tree.insert(tree.root,8);
        tree.root=tree.insert(tree.root,4);
        tree.root=tree.insert(tree.root,6);
        tree.root=tree.insert(tree.root,5);

        
        System.out.print("TREE ELEMENTS : ");
        tree.preorder(tree.root);
        tree.root=tree.delete(tree.root,7);
         System.out.print("TREE ELEMENTS : ");
        tree.preorder(tree.root);
   
    }
}


class BST{
    Node root;
    class Node{
        Node left;
        Node right;
        int data;
        Node(int data){
           this.data=data; 
           this.right=null;
           this.left=null;
    }
    } 
    
       
      Node insert(Node temp,int value){
          if(temp==null){
              return new Node(value);
          }
          if(value<temp.data){
              temp.left=insert(temp.left,value);
          }
          else if(value>temp.data){
              temp.right=insert(temp.right,value);
          }
          return temp;
      }
      
      void preorder(Node temp){
          if(temp==null)
          return;
          System.out.print(temp.data+" ");
          preorder(temp.left);
          preorder(temp.right);
      }
      
      Node delete(Node temp,int value){
        if(temp==null)
        return null;
        if(value<temp.data){
            temp.left=delete(temp.left,value);
        }
        else if(value>temp.data){
            temp.right=delete(temp.right,value);
        }
        else if(temp.data==value){
            if(temp.right==null && temp.left==null)
            return null;
            else if(temp.right==null && temp.left!=null){
                temp=temp.left;
            }
            else if(temp.right!=null && temp.left==null){
                temp=temp.right;
            }
            else if (temp.right!=null && temp.left!=null){
                Node node=findMin(temp.left);
                temp.data=node.data;
                temp.left=delete(temp.left,node.data);
            }
        
        }
        
        
        return temp;
      }
      
      Node findMin(Node temp){
          while(temp.left!=null){
              temp=temp.left;
          }
          return temp;
      }
      
      
}
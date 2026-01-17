class Question3{
    public static void main(String[] args) {
        BST tree=new BST();
        tree.root=tree.insert(tree.root,7);
        tree.root=tree.insert(tree.root,8);
        tree.root=tree.insert(tree.root,6);
        tree.root=tree.insert(tree.root,9);
        tree.root=tree.insert(tree.root,2);
        tree.root=tree.insert(tree.root,1);
        tree.root=tree.insert(tree.root,5);
    
    System.out.print("Tree elements with inorder : ");
    tree.inorder(tree.root);
        
    System.out.print("\nRoot 2 subtree with inorder : ");
    tree.inorder(tree.FoundNode(tree.root,2));
      
        
    
}

}

class BST{
    Node root;
    class Node{
        int data;
        Node left;
        Node right;
        Node(int d){
            this.data=d;
            this.right=null;
            this.left=null;
        }
    }
    Node insert(Node temp,int value){
        if(temp==null){
            temp=new Node(value);
            return temp;
        }
        if(value<temp.data){
            temp.left=insert(temp.left,value);
        }
        else if(value>temp.data){
            temp.right=insert(temp.right,value);
        }
        return temp;
    }
   
    boolean isEmpty(){
        if(root==null){
            return true;
        }
        else
        return false;
    }
    

    void inorder(Node temp){
        if(temp==null){
            return;
        }
        inorder(temp.left);
        System.out.print(temp.data+" ");
        inorder(temp.right);
        
    }
    
   
 
   Node FoundNode(Node root,int value){
       if(root==null){
           return null;
       }
       if(value>root.data){
           return FoundNode(root.right,value);
       }
       else if(value<root.data){
           return FoundNode(root.left,value);
      }
      else{
          return root;
      }
   } 
}


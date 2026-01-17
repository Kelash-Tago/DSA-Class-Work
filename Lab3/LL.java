class LL{
 
	Node head;

	class Node{
	int data;
	Node next;
	Node previous;
	Node(int d){
	this.data=d;
	this.next=null;
	this.previous=null;
      }
    }




	void addFirst(int data){
	Node newNode = new Node(data);
	
	if(head==null){
	head=newNode;
	return;
      }
	head.previous=newNode;
	newNode.next=head;
	head=newNode;
     }
	  
	  
	  
	  
	 int getFrontItem(){
		if(head==null){
			System.out.println("List is empty.");
			return -1;
		}
	 return head.data;}
		
		void removeFrontItem(){
			if(head==null){
				System.out.println("List is empty already.");
			return;
		}
		head=head.next;
		head.previous=null;
	 }
	 
   void addToBack(int d){
	   Node tempNode=head;
		Node newNode=new Node(d);
		while(tempNode.next!=null){
				tempNode=tempNode.next;
				
		}
		tempNode.next=newNode;
		newNode.previous=tempNode;
   }

 
 
	void remove(int key){
	    if(head==null){
	        System.out.println("Link list is empty there is no key in the list.");
	    }
		Node tempNode=head;
		
		if(head.data==key && head.next!=null){
			head=head.next;
			head.previous=null;
		return;
		}
		
		if((head.data==key && head.next==null)){
		    head=null;
		}
		while(tempNode.next!=null){
			
			if(tempNode.next.data==key && tempNode.next==null ){
				tempNode.next=tempNode;
			}
			else if(tempNode.next.data==key){
		    tempNode.next.next.previous=tempNode;
			tempNode.next=tempNode.next.next;
			break;}
			
			tempNode=tempNode.next;
			
		}
	
	}



   void removeBackItem(){
		
		
		if(head==null) return;
		if(head.next==null){
			head=null;
			return;
		}
		Node currentNode=head.next;
		Node  previousNode=head;
		
		
		while(currentNode.next!=null){
			currentNode=currentNode.next;
            previousNode=previousNode.next;
		}
		previousNode.next=null;
		
	}  



	 void printList(){
		Node tempNode=head;
	while(tempNode!=null){
		System.out.print(tempNode.data+" ");
	tempNode=tempNode.next;
		

		}
		tempNode=null;
		
	 }
	 
	 
	 int getBackItem(){
		 Node tempNode=head;
		 if(head==null){
			 System.out.println("List is empty.");
			 return -1;
		 }
	 if(head.next==null){
		return head.data;
		
	 }
	 
	 while(tempNode.next!=null){
		 
		  tempNode= tempNode.next;
	 }
	 
	 return tempNode.data;	 
	 }
	 
	 boolean find(int key){
		 if(head==null){
			 System.out.println("Lis is empty ");
			 return false;
			 
		 }
		 if(head.data==key) return true;
		  Node tempNode=head;
		  while(tempNode!=null){
			  if(tempNode.data==key)
				  return true;
			 tempNode=tempNode.next;
		  }
		  
		  return false;
	 }
	 
	 boolean isListEmpty(){
	     if(head==null)
	     return true;
	     
	     else 
	     return false;
	 }
	 


	public static void main(String args []){
	LL List=new LL();
	System.out.println("Element added using addFirst: " + 3);
	List.addFirst(3);
    System.out.println("Element added using addFirst: " + 2);
	List.addFirst(2);
	System.out.println("Element added using addFirst: " + 2);
	List.addFirst(2);
    System.out.println("Element added using addFirst: " + 1);
	List.addFirst(1);
	 System.out.println("First item "+List.getFrontItem());
	 List.removeFrontItem();
	  System.out.println("First item removed successfully");
	 
	  List.printList();
	   List.addToBack(4);
	   System.out.println();
	   System.out.println("after adding element."+4);
        List.printList();
		List.remove(2);
		System.out.println();
		System.out.println("after removing element:"+ 2);
		 List.printList();
		 System.out.println();
		 System.out.println("after removing last element:");
		 List.removeBackItem();
		 List.printList();
		 
		 System.out.println();
		  System.out.println("Last item of the list: "+List.getBackItem());
		  
		   System.out.println("Element 3 is present : "+List.find(3));
		   
		   System.out.println("List is empty :"+List.isListEmpty());
		  
		 
   }
}
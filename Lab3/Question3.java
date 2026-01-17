class Question3{
	Node head;
	Node tail;
	 
	 class Node{
		 int data;
		 Node previous;
		 Node next;
		 Node(int d){
			 this.data=d;
			 this.next=null;
		 }
	 }
	 
	 void addToFront(int data){
	     Node newNode=new Node(data);
	
	     if(head==null){
	         head=newNode;
	         tail=newNode;
	         return;
	     }
	     
	     newNode.next=head;
	     tail.next=newNode;
	     head=newNode;
	 }
	 
	 
	 void removeFrontItem(){
	     if(head==null){
	         System.out.println("List is empty.");
	         return;
	     }
	     tail.next=head.next;
	     head=head.next;
	     System.out.println("First item removed successfully.");
	 }
	 
	 
	 void addToBack(int data){
		 Node newNode = new  Node(data);
		 if(head==null){
			 head=newNode;
			 tail=newNode;
			 return;
		 }
		 else {
			 tail.next=newNode;
			 newNode.next=head;
			 tail=newNode;
		 }
		 
	 }
	 
	 void removeBackItem(){
	     if(head==null){
	         System.out.println("List is empty.");
	         return;
	     }
	     
	   Node temp = head;
        while (temp.next != tail) { 
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        tail.next=head;  
    }

	 
	 
	 
	 void printList(){
		Node tempNode=head;
	while(true){
		System.out.print(tempNode.data+" ");
		 if(tempNode==tail)
	    break;
	    tempNode=tempNode.next;
	    
	}
   }
   
 
   
   
	public static void main(String args[]){
		Question3 list=new Question3();
		System.out.println("");
		list.addToBack(2);
		System.out.println("Added element in linked list :2");
		list.addToBack(3);
		System.out.println("Added element in linked list :3");
	
       System.out.println("Added element in linked list :4");
		list.addToBack(4);

		System.out.println("List : ");
        list.printList();
        System.out.println("");
        System.out.println("Removed last item from List");
        list.removeBackItem();
        System.out.println("List : ");
        list.printList();
        System.out.println("");
         System.out.println("Adding in front 1");
         list.addToFront(1) ;
         System.out.println("List : ");
        list.printList();
        System.out.println("");
        list.removeFrontItem();
        System.out.println("List : ");
        list.printList();
        System.out.println("");
        
        
        


		
	
		
	}
}
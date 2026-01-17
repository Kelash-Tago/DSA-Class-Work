class Question2{
	Node head;
	Node tail;
	 
	 class Node{
		 int data;
		 Node previous;
		 Node next;
		 Node(int d){
			 this.data=d;
			 this.next=null;
			 this.previous=null;
		 }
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
			 newNode.previous=tail;
			 tail=newNode;
		 }
		 
	 }
	 
	 void removeBackItem(){
	     if(head==null){
	         System.out.println("List is empty.");
	         return;
	     }
	     
	   Node temp = head;
        while (temp.next != tail) { // traverse to second last node
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;  
    }

	 
	 
	 
	 void printList(){
		Node tempNode=head;
	while(tempNode!=null){
		System.out.print(tempNode.data+" ");
	tempNode=tempNode.next;
	}
   }
   
   void printInReverseOrder(){
       Node temp=tail;
       while(temp!=null){
           System.out.print(temp.data+" ");
           temp=temp.previous;
       }
   }
   
   
	public static void main(String args[]){
		Question2 list=new Question2();
		System.out.println("");
		list.addToBack(2);
		System.out.println("Added element in linkes list :2");
		list.addToBack(3);
		System.out.println("Added element in linkes list :3");
	
       System.out.println("Added element in linkes list :3");
		list.addToBack(4);
		System.out.println("List : ");
        list.printList();
        System.out.println("");

    	System.out.println("Removing last element from List.");
		list.removeBackItem();
		System.out.println("List : ");
        list.printList();
        System.out.println("");
         System.out.println("Added element in linkes list :4");
		list.addToBack(4);
		 System.out.println("Added element in linkes list :5");
		list.addToBack(5);
    	System.out.print("List : ");
    	 list.printList();
    	 System.out.println();
    	System.out.println("Printing in reverse order: ");
    	list.printInReverseOrder();


		
	
		
	}
}
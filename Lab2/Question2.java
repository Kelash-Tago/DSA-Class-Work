class Question2{
	Node head;
	Node tail;
	 
	 class Node{
		 int data;
		 Node next;
		 Node(int d){
			 this.data=d;
			 this.next=null;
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
   
   
	public static void main(String args[]){
		Question2 list=new Question2();
		list.addToBack(2);
		list.addToBack(3);
		list.addToBack(4);
		list.removeBackItem();
		
		list.printList();
		
		
	}
}
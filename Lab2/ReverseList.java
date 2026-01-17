class ReverseList {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
	
	
	void addToBack(int d){
		Node newNode=new Node(d);
		
		if(head==null){
			head=newNode;
			return;
		}
			
	   Node tempNode=head;
		
		while(tempNode.next!=null){
				tempNode=tempNode.next;
				
		}
		tempNode.next=newNode;
   }
   
   
   
   
   
   
	 void printList(){
		Node tempNode=head;
	while(tempNode!=null){
		System.out.print(tempNode.data+" ");
	tempNode=tempNode.next;
	}
   }

void reverseList(){
    Node previous=null;
    Node current = head;
    Node next=null;
    
    while(current!=null){
        next=current.next;
        current.next=previous;
        previous=current;
        current=next;
        
    }
    head=previous;
    System.out.println("List reversed successfully.");
}


    public static void main(String args[]) {
		ReverseList List = new ReverseList();
      List.addToBack(1);
	  List.addToBack(2);
	  List.addToBack(3);
	  List.addToBack(4);
	  List.printList();
	  System.out.println();
	  List.reverseList();
	  
	   List.printList();
       
    }
}
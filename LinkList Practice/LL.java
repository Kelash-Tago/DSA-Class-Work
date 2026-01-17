class LL{
 
	Node head;

	class Node{
	int data;
	Node next;
	Node(int d){
	this.data=d;
	this.next=null;
      }
    }

	void addFirst(int data){
	Node newNode = new Node(data);
	
	if(head==null){
	head=newNode;
	return;
      }
	
	newNode.next=head;
	head=newNode;
     }
	  
	 int getFrontItem(){
		if(head==null){
			System.out.println("List is empty.");
			return -1;
		}
		return head.data;
	 }

	 void printList(){
		Node tempNode=head;
	while(tempNode!=null){
		
		System.out.print(tempNode.data+" ");

		}
	 }


	public static void main(String args []){
	LL List=new LL();
	List.addFirst(3);
	//List.addFirst(2);
	List.addFirst(1);
	List.getFrontItem();
   }
}
public class Question2{
    public static void main(String args[]){
         Q q = new Q();
         q.enQueue(1);
          q.enQueue(2);
           q.enQueue(3);
            q.enQueue(4);
            q.print();
         q.deQueue();
         q.deQueue();
         q.deQueue();
         q.print();
         System.out.println("lenght of queue is : "+q.getSize());
         
    }
   
}


class Q{
    Node head;
    Node tail;
    int size=0;
    
    class Node{
         int data;
         Node next;
        Node(int data){
           this.data=data;
           this.next=null;
        }
         
         
     }
     
     
     
      void addToBack(int data){
		 Node newNode = new  Node(data);
		 if(head==null){
			 head=newNode;
			 tail=newNode;
			 size++;
			 return;
		 }
		 else {
			 tail.next=newNode;
			 tail=newNode;
			 size++;
		 }
	 }// addback method 
	  
	  
	  void removeFront(){
	      if(head==null){
	          System.out.println("q is empty.");
	          return;
	      }
	      
	      head=head.next;
	      size--;
	      System.out.println("item removed successfully");
	  }
	  
	  
	   void print(){
		Node tempNode=head;
	while(tempNode!=null){
		System.out.print(tempNode.data+" ");
	tempNode=tempNode.next;
	}
	System.out.println();
   }
   
   
	  
	  void enQueue(int data){
	      addToBack(data);
	  }
	  
	  void deQueue(){
	       removeFront();
	  }
	  
	  int getSize(){
	      return size;
	  }
	 
	  
	  
}


class Question3{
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
   
   
   int get(int index){
       if(head==null){
          System.out.println("Doest not exist because list is empty.");
            return -1;
       }
       Node temp=head;
       int a=0;
       while(temp!=null){
           if(index==a){
               return temp.data;
           }
           temp=temp.next;
           a++;
       }
       
       return -1;
   }
   
   void insertAt(int index,int data){
      
       
       Node newNode=new Node(data);
       
       Node temp=head;
       int a=0;
         
           if(index==0){
               newNode.next=temp;
               head=newNode;
               return;
               
           }
       
       while(temp.next!=null){
         
           
           if(a==index-1){
              newNode.next=temp.next;
              temp.next=newNode;
              break;
            
           }
           
          
           
           a++;
           temp=temp.next;
       }
       
   }
   
   
   void removeFrom(int index){
       if(index==0){
           head=head.next;
           return;
       }
       Node temp=head;
       Node prev=head;
       int count=1;
       while(temp!=null){
          
          
            if(count==index){
              break;
           }
           
            temp=temp.next;
             count++;
       }
       temp.next=temp.next.next;
   }
   
   
   
   int getLength(){
       int count=0;
       Node temp=head;
       
       while(temp!=null){
           count++;
           temp=temp.next;
       }
        return count;
   }
   
   
   
	public static void main(String args[]){
		Question3 list=new Question3();
		list.addToBack(2);
		list.addToBack(3);
		list.addToBack(4);
		list.addToBack(5);
		list.printList();
		System.out.println();
		System.out.println("Key data at inex 1: "+list.get(1));
		
		System.out.println("inserting data");
        list.insertAt(2,15);
        list.insertAt(0,9);
        list.printList();
        list.removeFrom(3);
        	
        System.out.println();
		System.out.print("After removal of index 3 :");
         list.printList();
         System.out.println();
         System.out.println("Length of the linked list is : "+list.getLength());
         
		
	}
}
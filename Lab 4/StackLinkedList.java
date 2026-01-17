public class StackLinkedList{
	Node top;
	int size=0;
	
	void push(int data){
	    Node newNode  = new Node(data);
	    	if(top==null){
		    top=newNode;
		    size++;
		    System.out.println("node added successfully with data "+data);
		    return;
		}
		newNode.next=top;
		top=newNode;
		size++;
		System.out.println("node added successfully with data "+data);
		
	}
	
	
	void pop(){
	   if(top==null) {
	       System.out.println("stack is empty");
	       return;
	   }
	       
	       System.out.println("node removed successfully with data : "+top.data);
	       top=top.next;
	   size--;
	}
	
	void printStack(){
	    Node temp=top;
	    System.out.println("stack elements : ");
	    while(temp!=null){
	       System.out.print(temp.data+" ");
	       temp=temp.next;
	    }
	    System.out.println("");
	}
	
	int peek(){
	    if(top==null){
	        System.out.println("stack is empty ");
	        return -1;
	    }
	        else 
	        return top.data;
	}
	
	int getSize(){
	    
	   return size;
	}
	
	
	boolean isEmpty(){
	    if(top==null)
	    return true;
	    else 
	    return false;
	}
	
	
	
	public static void main(String args[]){
		StackLinkedList stack = new StackLinkedList();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.printStack();
        stack.pop();
        stack.printStack();
        System.out.println("Peak element : "+stack.peek());
        System.out.println("size of stack is "+stack.getSize());
        
        System.out.println("stack is empty : "+stack.isEmpty());
	}
}

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
	
}
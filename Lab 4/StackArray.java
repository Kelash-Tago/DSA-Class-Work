public class StackArray{
	int top;
	int stack[];
	int capacity;
	StackArray(int size){
		this.capacity=size;
		stack=new int[capacity];
		this.top=-1;
	}
	void push(int data){
		if(top==capacity-1){
			System.out.println("Stack is overflow.");
			return;
		}
		stack[++top]=data;
		System.out.println(data+"  added to stack successfully.");
		
	}
	
	
	
	void pop(){
	    if(top==-1){
	        System.out.println("stack is empty.");
	        return;
	    }
	    top--;
	    System.out.println("Last element deleted successfully.");
	}
	
	
	void print(){
		System.out.print("Stack elements: ");
		for(int i=0;i<=top;i++){
			System.out.print(stack[i]+" ");
			
		}
		System.out.println();
	}
	
	
	
	boolean isEmpty(){
	    if(top<0){
	        return true;
	    }
	    else 
	    return false;
	}
	
	
	boolean isFull(){
	    if(top==capacity-1)
	        return true;
	        
	    else 
	    return false;
	}
	
	
	
	void sortStack(){
	    for(int i=0;i<top;i++){
	        for(int j=0;j<top-i;j++){
	             if (stack[j] > stack[j + 1]) {
                    
                    int temp = stack[j];
                    stack[j] = stack[j + 1];
                    stack[j + 1] = temp;
	        }
	    }
	}
	System.out.println("stack sorted successfully..");
  }
	
	
	public static void main(String args[]){
	  StackArray stack=new StackArray(8);
	  System.out.println("List is empty: "+stack.isEmpty());
	  stack.push(2);
	  stack.push(4);
	  stack.push(3);
	  stack.push(1);
	  stack.print();
	  stack.sortStack();
	   stack.print();
  
	  
	 
	}
}
public class qUsingStacks{
    public static void main(String args[]){
        MyQueue q = new MyQueue(4);
        q.push(1);
        q.push(2);
        q.push(3);
        q.push(4);
        q.push(5);
        q.display();
        
        System.out.println("poped value from q is : "+q.pop());
        System.out.println("poped value from q is : "+q.pop());
        System.out.println("poped value from q is : "+q.pop());
        System.out.println("poped value from q is : "+q.pop());
        System.out.println("poped value from q is : "+q.pop());
        
         q.display();
    }
    
}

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
	
	
	
	int pop(){
	    if(top==-1){
	        return -1;
	    }
	    
	   return stack[top--];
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
	
	
	void print(){
		System.out.print("Stack elements: ");
		for(int i=0;i<=top;i++){
			System.out.print(stack[i]+" ");
			
		}
		System.out.println();
	}

	
}
class MyQueue {
    int capacity;
    StackArray stack1;
    StackArray stack2;

    public MyQueue(int size) {
        this.stack1=new StackArray(size);
        this.stack2=new StackArray(size);
        this.capacity=size;
    }
    
    public void push(int x) {
        stack1.push(x);
    }
    
    public int pop() {
        if(stack1.top==-1){
            return -1;
        }
        
      for(int i=stack1.top ;i>=0;i--){
          stack2.stack[++stack2.top]=stack1.stack[stack1.top--];
      }
      
      int popValue=stack2.stack[stack2.top--];
      
      for(int i=stack2.top;i>=0;i--){
          stack1.stack[++stack1.top]=stack2.stack[stack2.top--];
      }
      
      
      return popValue;
    }
    
    public int peek() {
       if(stack1.top==-1){
            return -1;
        }
    else 
    return stack1.stack[stack1.top];
    }
    
    public boolean empty() {
        if(stack1.top==-1){
            return true;
        }
        else
        return false;
    }
    
    
    
   void display(){
       stack1.print();
   }
}

public class Question4{
	 char stack[];
	int capacity;
	int top;
	public Question4 (int size ){
		this.capacity=size;
		stack=new char[capacity];
		top=-1;
	}
	
	void push(char data){
		if(top==capacity-1){
			System.out.println("Stack is overflow.");
			return;
		}
		stack[++top]=data;
	
		
	}
	
	char pop(){
	    if(top==-1){
	        
	        return 0;
	    }
	    
	    
	 return stack[top--];
	}
	
	boolean isPalindrome(String str){
	    char arr[]=str.toCharArray();
	    for(int i=0;i<arr.length;i++){
	        push(arr[i]);
	    }
	    for(int i=0;i<arr.length;i++){
	        if(arr[i]!=pop())
	        return false;
	    }
	    
	    
	   return true; 
	}


	public static void main(String argsp[]){
		
		Question4 stack=new Question4(50);
		String str="kelash";
		System.out.println("string ' "+str+" 'is palindrome : "+stack.isPalindrome(str));
	}
}

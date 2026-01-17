public class Brackets{
    char stack[];
    int top;
    int capacity;
    public Brackets(int size){
        this.capacity=size;
        stack=new char[size];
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
	
   boolean isBalaned(String str){
       if(str.length()%2!=0) return false;
       char a=str.charAt(0);
       for(int i=0;i<str.length();i++){
           a=str.charAt(i);
           if(a=='('||a=='{'||a=='['){
               push(a);
           }
           else {
               if(top==-1)
               return false;
               
               char b=pop();
               
               if(a==')' && b!='(' || a=='}' && b!='{'|| a==']' && b!='[')  return false;
               
           }
           
       }
       
       return (top==-1);
   } 
    
    public static void main(String args[]){
       Brackets stack=new Brackets(50);
       String str="{({{}()[]})}[]";
       System.out.println(str+" is balanced : "+stack.isBalaned(str));
    }
}
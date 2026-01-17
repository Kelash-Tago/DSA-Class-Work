import java.util.ArrayList;
public class Question3{
	int top;
	ArrayList<Integer> list  ;
	 Question3(){
	     top=-1;
		 list=new ArrayList<>();
	 }
	 
	void push(int data){
	     list.add(++top,data);
	     System.out.println("item is pushed successfully with data : "+ data);
	 }
	 
	 void pop(){
	     if(top==-1){
	         System.out.println("List is empty cant remove ");
	         return;
	     }
	    System.out.println("item is removed successfully with data : "+list.get(top));
	     list.remove(top--);
	 }
	 
	 int peek(){
	     if(top==-1){
	         System.out.println("list is empty.");
	         return -1;
	     }
	    return list.get(top); 
	 }
	 
	 boolean isEmpty(){
	     if(top==-1){
	         return true;
	     }
	     else 
	     return false;
	 }
	 
	 int getSize(){
	     return list.size();
	 }
	
	 
	 
	 public static void main(String args[]){
	     Question3 stack= new Question3();
	     stack.push(1);
	     stack.push(2);
	     stack.push(3);
	     System.out.println(stack.list);
	     stack.pop();
	     System.out.println(stack.list);
	     System.out.println("Peak element is :"+stack.peek());
	    System.out.println("stack is empty : "+stack.isEmpty());
	    System.out.println("Size of list is : "+stack.getSize());
	 }
	 
}
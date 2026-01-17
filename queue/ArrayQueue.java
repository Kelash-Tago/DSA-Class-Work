
class Queue{
    int arr[];
    int end;
    int front;
    int capacity;
    Queue(int size){
        this.capacity=size;
        end =-1;
        front=-1;
        arr=new int[size];

    }
    
    void enQueue(int a){
        if(front==-1){
            arr[++front]=a;
            end++;
             System.out.println("first element added successfully.");
            return;
        }
        
        
        if((end+1)%capacity==front){
      System.out.println("queue is overflowed");
            return;
        }
        
        
        else{
            end++;
             arr[end%capacity]=a;
              System.out.println("element added successfully.");
            }
       
        }
        
        
        
        void print(){
              if(front ==-1 && end ==-1){
                  System.out.println("list is empty.");
                 return;
             }
             System.out.print("Queue elements : ");
           
            for(int i=front;i<=end;i++){
                 System.out.print(arr[i]+" ");
            }
             System.out.println();
        }
        
        
            
    boolean isFull(){
        if((end+1)%capacity==front){
            return true;
        }
        else
        return false;
    }
        
       
       
       void deQueue(){
           if(front==-1) return;
           
          if(end==front){
              end=-1;
              front=-1;
              
              System.out.println("front and end is same so last element removed successfully..");
              return;
            
          }
          
         front= (front+1)%capacity;
          System.out.println("element removed successfully..");
      }
   
   
}

class Main {
    public static void main(String[] args) {
        Queue q=new Queue(5);
        q.enQueue(1);
        q.enQueue(2);
        q.enQueue(3);
        q.enQueue(4);
        q.enQueue(5);
        q.enQueue(6);
        q.print();
        q.deQueue();
        
         q.deQueue();
         q.deQueue();
         q.deQueue();
         q.deQueue();
         q.print();
    
      System.out.println("q is full "+q.isFull());
       
    }
}
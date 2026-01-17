
public class SortedQ{
    public static void main(String[] args) {
        Queue q=new Queue(5);
       
        q.enQueue(4);
        q.enQueue(7);
        q.enQueue(4);
        q.enQueue(1);
        q.enQueue(9);
        q.enQueue(3);
        q.print();
        q.sortQ();
        q.print();

       
    }
}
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
        
       
       
      
      
      
      void sortQ(){
          if(front==-1){
              System.out.println("Q is empty.");
              return ;
          }
          
          for(int i=0;i<end;i++){
              for(int j=0;j<end-i;j++){
                  if(arr[j]>arr[j+1]){
                      int temp=arr[j];
                      arr[j]=arr[j+1];
                      arr[j+1]=temp;
                  }
              }
          }
          System.out.println("Q sorted successfully ");
      }
   
   
}

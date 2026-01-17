public class Question5 {
    Node head;  
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

   
    void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode; 
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

   
    void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

   int lengthOfList(){
       int count=0;
       Node temp = head;
       while(temp!=null){
           count++;
           temp=temp.next;
       }
       
       return count;
   }
   
   int midPointOfList(){
       int length= lengthOfList();
       int mid=length/2;
       Node temp=head;
       int count=1;
       while(temp!=null){
           if(count==mid){
               return temp.data;
           }
           temp=temp.next;
           count++;
       }
       return -1;
   }

    public static void main(String args[]) {
        Question5 list = new Question5();

        
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.printList();
        System.out.println("Length of list is : "+list.lengthOfList());
        System.out.println("Mid of the list is : "+list.midPointOfList());
    }
}

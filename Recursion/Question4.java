public class Question5{
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static void printNodes(Node head) {
        if (head == null) {
            return; 
        }
        System.out.print(head.data + " "); 
        printNodes(head.next); 
    }

   

    public static void main(String[] args){
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        System.out.print("Linked List all nodes values :");
        printNodes(head);

      
    }
}

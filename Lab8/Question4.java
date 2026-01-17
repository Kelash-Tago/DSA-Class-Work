class Question4{
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    static void printForward(Node head){
        Node temp = head;
        System.out.print("List (forward): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void printBackward(Node tail){
        Node temp = tail;
        System.out.print("List (backward): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    static Node insertionSort(Node head){
        if (head == null || head.next == null)
            return head;

        Node current = head.next;

        while (current != null){
            Node nextNode = current.next; 
            Node move = current.prev;

            while (move != null && move.data > current.data) {
                move = move.prev;
            }

            if (current.prev != null)
                current.prev.next = current.next;
            if (current.next != null)
                current.next.prev = current.prev;

            
            if (move == null) {
                current.prev = null;
                current.next = head;
                head.prev = current;
                head = current;
            } else { 
                current.next = move.next;
                if (move.next != null)
                    move.next.prev = current;
                move.next = current;
                current.prev = move;
            }

            current = nextNode;
        }
        return head;
    }

    public static void main(String[] args){
        Node n1 = new Node(30);
        Node n2 = new Node(10);
        Node n3 = new Node(50);
        Node n4 = new Node(20);
        Node n5 = new Node(40);

        // connect nodes
        n1.next = n2;
        n2.prev = n1;
        n2.next = n3;
        n3.prev = n2;
        n3.next = n4;
        n4.prev = n3;
        n4.next = n5;
        n5.prev = n4;

        System.out.println("Unsorted Doubly Linked List:");
        printForward(n1);
        Node sortedHead = insertionSort(n1);

        System.out.println("Sorted Doubly Linked List:");
        printForward(sortedHead);
    }
}

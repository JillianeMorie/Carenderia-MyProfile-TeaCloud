public class singlyll{


    public static void main(String[] args) {
    
        
            private Node head; // Head of the list
        
            // Node class representing each element in the list
            private static class Node {
                int data;
                Node next;
        
                Node(int data) {
                    this.data = data;
                    this.next = null;
                }
            }
        
            // Method to insert a new node at the end of the list
            public void insert(int data) {
                Node newNode = new Node(data);
                if (head == null) {
                    head = newNode;
                } else {
                    Node current = head;
                    while (current.next != null) {
                        current = current.next;
                    }
                    current.next = newNode;
                }
            }
        
            // Method to delete the first occurrence of a specific value
            public void delete(int value) {
                if (head == null) {
                    return; // List is empty
                }
        
                if (head.data == value) {
                    head = head.next; // Remove head node
                    return;
                }
        
                Node current = head;
                while (current.next != null && current.next.data != value) {
                    current = current.next;
                }
        
                if (current.next != null) {
                    current.next = current.next.next; // Bypass the node to delete
                }
            }
        
            // Method to display all elements in the list
            public void display() {
                Node current = head;
                while (current != null) {
                    System.out.print(current.data + " ");
                    current = current.next;
                }
                System.out.println();
            }        
    }

}



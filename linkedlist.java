package dsa;

class linkedlist {
    Node head = null;

    public void add(int data) {
        Node newn=new Node(data);
        if (head==null) {
            head=newn;
            
        }
        else{
            Node ref=head;
            while (ref.next!=null) {
                ref=ref.next;
                
            }
            ref.next=newn;
        }
       
    }

    // Helper method to display the list
    public void printList() {
        
        Node p=head;
        while (p!=null) {
            System.out.print(p.data+" ");
            
            p=p.next;
            
        }
        // System.out.println();
        if (head == null) {
            System.out.println("Null");
            
        }
    }

}

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

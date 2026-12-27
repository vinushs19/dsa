package dsa;

class linkedlist {
    Node head = null;

    public void add(int data) {
        Node newn = new Node(data);
        if (head == null) {
            head = newn;

        } else {
            Node ref = head;
            while (ref.next != null) {
                ref = ref.next;

            }
            ref.next = newn;
        }

    }

    public void printList() {

        Node p = head;
        while (p != null) {
            System.out.print(p.data + " ");

            p = p.next;

        }
        System.out.println();
        if (head == null) {
            System.out.println("Null");

        }
    }

    void insert(int exist, int neone) {
        Node dum = head;

        while (dum != null) {
            if (dum.data == exist) {
                dum.data = neone;
                break;
            }
            dum=dum.next;

        }

    }

    public void delet(int exist) {
         Node dum = head;
         Node dum2=head;
        while (dum!=null) {
           if (dum.data==exist) {
            System.out.println(dum.data);
            dum2=dum2.next;dum2=dum2.next;
            dum=null;
            dum=dum2;
            System.out.println(dum.data+" "+ dum2.data);

            
           } 

            dum=dum.next;
            dum2=dum2.next;
            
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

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
        
        Node refh=head;
        Node refh1=head;
        Node nn=null;
        
        
        while (refh!=null || refh1==null) {
            if (refh.data==exist) {
                refh=refh.next;
                continue;}
               int v=refh.data;
            insert(refh1.data,refh.data);
            refh=refh.next;
            refh1=refh1.next;
            if (refh.data==v) {
                refh=nn; 

                
            }
            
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

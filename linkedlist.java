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
        Node tem1=new Node(1);
        Node tem11=tem1;
        
        Node tem2=new Node(1);
         while (head!=null) {
            
            if (head.data==exist) {
                
            }
            else{
                tem11=head;
            tem11=tem11.next;
            head=head.next;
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

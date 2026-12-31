package dsa;

class linkedlist {
    Node head = null;
    Node temp = null;

    public void add(int data) {
        Node newn = new Node(data);
        if (head == null) {
            head = newn;

        } 
        else {
            Node ref = head;
            while (ref.next != null) {
                ref = ref.next;

            }
            ref.next = newn;
        }
    }

    public void tempadd(int data) {
        Node newn = new Node(data);
        if (temp == null) {
            temp = newn;

        } else {
            Node ref = temp;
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

    public void printList(Node n) {

        Node p = n;
        while (p != null) {
            System.out.print(p.data + " ");

            p = p.next;

        }
        System.out.println();
        if (n == null) {
            System.out.println("Null");

        }

    }

    void update(int exist, int neone) {
        Node dum = head;

        while (dum != null) {
            if (dum.data == exist) {
                dum.data = neone;
                break;
            }
            dum = dum.next;

        }

    }

    public void delet(int exist) {
        temp = null;
        Node refh = head;

        while (refh != null) {
            if (refh.data != exist) {
                tempadd(refh.data);
            }
            refh = refh.next;

        }

        head = temp;

    }

    void insertbet(int pre, int aft, int newmid) {
        temp = null;
        Node refh = head;

        while (refh.data != aft) {
            tempadd(refh.data);
            refh = refh.next;
        }
        tempadd(newmid);
        tempadd(refh.data);
        refh = refh.next;

        while (refh != null) {
            tempadd(refh.data);
            refh = refh.next;

        }
        head = temp;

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

public class queue {
    int[] arg;
    int[] temp=new int[0];
    int siz = 0;

    void enqueu(int val) {
        if (siz != 0) {
             temp = new int[siz];
             cpy(temp, arg);
        }
       
        siz++;
        arg = new int[siz];
        arg[temp.length] = val;
        cpy(arg,temp);
        temp=new int[0];
    }

   
    void dequeu(){
        if (siz>0) {
            
            temp=new int[siz];
            siz--;
            cpy(temp, arg);
            arg=new int[siz];
            dcpy( arg,temp);
            temp=new int[0];
                       
        }
        



    }

    void print() {
        for (int i = 0; i < arg.length; i++) {
            System.out.print(arg[i]+",");

        }
        
            System.out.println();

    }
     private void cpy(int[] temp, int[] arg) {
        for (int i = 0; i < arg.length; i++) {
            temp[i] = arg[i];

        }
        

    }private void dcpy(int[] temp, int[] arg) {
        for (int i = 1; i < arg.length; i++) {
            temp[i-1] = arg[i];

        }
        

    }

}
package dsa;

class linkedlist {
    node head =new  node(0);

    linkedlist(int data) {
        node fir=new  node(data);
        head = fir;
    }

    // node main = head;

    // void add(int data) {
    //     node sum = new node(data);
        
    //     while (main.next != null) {
    //         main = main.next;
    //     }
    //     main.next = sum;
    //     head = main;
    // }

    void print() {
        node nn = head;
        while (nn.next != null) {
            System.out.println();
            System.out.print(nn.data);
            nn = nn.next;
        }
        System.out.print(nn.data);
    }

}

class node {
    int data;
    node next;
    node(int data ){
        this.data=data;
        this.next=null;
    }

}
package dsa;

class myds {
    

}
class linkedlist {
    node head=new node();
    linkedlist(int data){
        head.data=data;}

    node main=head;
    void add(int data){
        node sum=new node();
        sum.data=data;
        while (main.next!=null) {
            main.next=sum;
            head=main;
        }
        if(main.next==null){
            
            
        }
        else{

        }

        

    }


    
}
 class node {
    int data;
    node next;

    
}
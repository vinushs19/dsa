package dsa;

import java.util.stream.*;

public class DSA {
    static Search serach = new Search();
    static Sort sort = new Sort();
    // static int val[] = { 10,50, 4, 5, 1, 3, 2, 7, 8, 9, 6, 11, 12, 15, 14, 13,
    // 20, 19, 18, 17, 16 };
    static int val[] = { 10, 50, 4, 5, 1 };
    static int randomInt;
    static int vals[] = IntStream.range(1, 100).toArray();
    static Prop p = new Prop();
    static linkedlist l = new linkedlist();
    static queue q=new queue();

    public static void main(String[] args) {
       for(int i=1;i<=11;i++){
        q.enqueu(i);
       }
       q.print();
       q.dequeu();q.dequeu();q.dequeu();q.dequeu();q.dequeu();q.dequeu();q.dequeu();q.dequeu();
       System.out.println("after dequeue");
        q.print();

        
       
    }
}

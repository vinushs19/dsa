package dsa;

import java.util.stream.*;

public class DSA {
    static Search serach = new Search();
    static Sort sort = new Sort();
    static int val[] = { 10,50, 4, 5, 1, 3, 2, 7, 8, 9, 6, 11, 12, 15, 14, 13, 20, 19, 18, 17, 16 };
    // static int val[] = { 10,50, 4, 5, 1 };
    static int randomInt;
    static int vals[] = IntStream.range(1, 100).toArray();
    static Prop p = new Prop();

    public static void main(String[] args) {
        linkedlist l=new linkedlist();
        int i=0;
        System.out.println("mm");
        while (i<=10) {
            l.add(++i);  
        }
        l.printList();
        
        System.out.println("mm");
        System.out.println("mm");
        
    }
}

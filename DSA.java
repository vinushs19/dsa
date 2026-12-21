package dsa;

import java.util.stream.*;

public class DSA {
    static Search serach = new Search();
    static Sort sort = new Sort();
    static int val[] = { 10,50, 4, 5, 1, 3, 2, 7, 8, 9, 6, 11, 12, 15, 14, 13, 20, 19, 18, 17, 16 };
    static int randomInt;
    static int vals[] = IntStream.range(1, 100).toArray();
    static prop p = new prop();

    public static void main(String[] args) {
        boolean t=true;
        // for(int i=0;t;i++){
        //     if (i>=5) {
        //         t=false;
                
        //     }
        //     System.out.println(i);
        // }
        // int n=10002222%100;
        // System.out.println(n);
        int num=10000;
        int new_num=0;
    //    for(int i=0;num!=0;i++){
    //     if (num==0) {
    //         break;
            
    //     }
    //     num-=new_num;
    //     new_num=num%10;
    //     num/=10;
        StringBuilder s=new StringBuilder("2");
        s.insert(0,"1");
        System.out.print(s);
        String ss=s.toString();
        
    //    }

    }
}

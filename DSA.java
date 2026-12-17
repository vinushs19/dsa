package dsa;

import java.util.stream.*;

public class DSA {
    static Search serach = new Search();
    static Sort sort = new Sort();
    static int val[] = { 10, 4, 5, 1, 3, 2, 7, 8, 9, 6, 11, 12, 15, 14, 13, 20, 19, 18, 17, 16 };
    static int randomInt;
    static int vals[] = IntStream.range(1, 100).toArray();
    static prop p = new prop();

    public static void main(String[] args) {
        System.out.print("\n sorted:" + p.isSortedAsc(val) + "\n");
        for (int val : val) {
            System.out.print(val + ",");
        }
        System.out.println();

        // sort.insertion(val);
        // sort.divideAndConcqure(val);
        sort.insertion(val);

        System.out.print("\n sorted:" + p.isSortedAsc(val));
        System.out.println();
        for (int val : val) {
            if (val==20) {
                System.out.print(val + "");
            }
            else
            System.out.print(val + ",");
        }

    }
}

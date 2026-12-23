package dsa;

final class Sort extends prop {
    int cc = 0;

    void merge(int[] arg) {
        int l = 0;
        int r = arg.length - 1;
        merge(arg, l, r);

    }

    void merge(int[] arg, int l, int r) {
        if (l < r) {
            int mid = (l + r) / 2;
            merge(arg, l, mid);
            merge(arg, mid + 1, r);

        }
        System.out.println(++cc);

    }

    void merging(int[] arg, int l, int mid, int r) {
        int[] larg=new int[mid-l];
        int[] rarg=new int[r-mid];
        int[] farg=new int[r];
        int i=0,j=0,k=0;
        while (l<r) {
            if (larg[i]>rarg[j]) {

                farg[k]=rarg[j];
                
                k++;
                
                j++;
                
            }
            else if (larg[i]<rarg[j]) {
                farg[k]=rarg[i];
                k++;
                i++;

                
            }
            
        }
    
    }

    void insertion(int[] arg) {
        int size = arg.length;

        for (int i = 1; i < size; i++) {
            int a = i - 1;
            int b = i;

            while (a >= 0 && arg[a] > arg[b]) {

                swap(a, b, arg);
                b--;
                a--;

            }

        }
    }

    void selectiont(int[] arg) {

        for (int i = 0; i < arg.length - 1; i++) {
            int min = giveMinIndex(i, arg);
            swap(min, i, arg);
        }
    }

    void divideAndConcqure(int[] arg) {
        divideAndConcqure(0, arg.length - 1, arg);
    }

    void divideAndConcqure(int low, int high, int[] arg) {
        if (!isSortedAsc(arg)) {

            if (low > high || high >= arg.length) {
                return;

            }
            int i = low - 1;
            for (int ii = low; ii < high; ii++) {
                if (arg[ii] < arg[high]) {
                    i++;
                    swap(i, ii, arg);
                }
            }
            i++;
            swap(i, high, arg);
            divideAndConcqure(low, i - 1, arg);
            divideAndConcqure(i + 1, high, arg);

        }
    }

}

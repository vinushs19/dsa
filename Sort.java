package dsa;

final class Sort extends prop {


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
            merging(arg, l, mid, r);

        }
        

    }

    void merging(int[] arg, int l, int mid, int r) {
    // 1. Correct sizes for subarrays
    int n1 = mid - l + 1;
    int n2 = r - mid;

    int[] larg = new int[n1];
    int[] rarg = new int[n2];

    // 2. Copy data from original array into temp arrays
    for (int i = 0; i < n1; i++) {
        larg[i] = arg[l + i];
    }
    for (int j = 0; j < n2; j++) {
        rarg[j] = arg[mid + 1 + j];
    }

    // 3. Merge temp arrays back into arg[l..r]
    int i = 0, j = 0;
    int k = l; // Start at l, not 0

    while (i < n1 && j < n2) {
        if (larg[i] <= rarg[j]) { // Use <= to handle duplicates
            arg[k] = larg[i];
            i++;
        } else {
            arg[k] = rarg[j];
            j++;
        }
        k++;
    }

    // 4. Copy any remaining elements of larg[]
    
    // 5. Copy any remaining elements of rarg[]
    while (i < n1) {
        arg[k] = larg[i];
        i++;
        k++;
    }


    while (j < n2) {
        arg[k] = rarg[j];
        j++;
        k++;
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

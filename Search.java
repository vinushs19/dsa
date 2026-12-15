package dsa;


class Search {

    int linear(int[] val, int target) {
        int len = val.length;
        // int count = 0;
        for (int i = 0; i < len; i++) {
            // count++;
            if (val[i] == target) {
                
                return i;
            }
        }
        return -1;
    }
    int binary(int[] val, int target) {
        int count = 0;
        int mid = val.length / 2;
        int left = 0;
        int right = val.length - 1;
        while (left <= right) {
            if (val[mid] == target) {
                System.out.println("bs_count" + count);
                System.out.println("find value is:" + val[mid]);
                return mid;
            } else if (mid < target) {
                count++;
                mid = (mid + right) / 2;

            } else {
                count++;
                right = mid;
                mid = (left + mid) / 2;
            }

        }

        return -1;
    }
}

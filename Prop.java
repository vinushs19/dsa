package dsa;


sealed class prop permits Sort{
    public void swap(int minindex, int maxindex, int[] arg) {
        int temp = arg[maxindex];
        arg[maxindex] = arg[minindex];
        arg[minindex] = temp;

    }

    public int giveMinIndex(int indexFrom, int[] arg) {

        int minIndex = indexFrom;

        for (int i = indexFrom + 1; i < arg.length; i++) {
            if (arg[i] < arg[minIndex]) {
                minIndex = i;
            }
        }

        return minIndex;

    }

    public int giveMaxIndex(int indexFrom, int[] arg) {
        int minIndex = indexFrom;

        for (int i = indexFrom + 1; i < arg.length; i++) {
            if (arg[i] > arg[minIndex]) {
                minIndex = i;
            }
        }

        return minIndex;
    }

    static  public boolean isSortedAsc(int arg[]) {
        for (int i = 0; i < arg.length - 1; i++) {
            if (arg[i] > arg[i + 1]) {
                return false;

            }

        }

        return true;
    }

    
}
 

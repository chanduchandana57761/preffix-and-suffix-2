public class Pivotindex {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 6};
        int len = arr.length;
        int pivot = -1;

        for (int k = 0; k < len - 1; k++) {
            int leftSum = 0;
            int rightSum = 0;
            pivot = k;

            for (int i = 0; i < len; i++) {
                if (i < pivot) {
                    leftSum += arr[i];
                } else if (i > pivot) {
                    rightSum += arr[i];
                }
            }

            if (leftSum == rightSum) {
                System.out.println("Pivot index is: " + pivot);
                break;
            }
        }
    }
}
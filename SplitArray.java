public class SplitArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 5};

        int totalSum = 0;
        for (int value : arr) {
            totalSum += value;
        }

        int leftSum = 0;
        int splitIndex = -1;

        for (int i = 0; i < arr.length - 1; i++) {
            leftSum += arr[i];
            int rightSum = totalSum - leftSum;

            if (leftSum == rightSum) {
                splitIndex = i;
                break;
            }
        }

        if (splitIndex != -1) {
            System.out.println("Split after index: " + splitIndex);
        } else {
            System.out.println("No equal-sum split found.");
        }
    }
}
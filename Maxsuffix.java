public class Maxsuffix {
    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 7, 8};
        int len = arr.length;
        int maxSuffixSum = Integer.MIN_VALUE;
        int suffixSum = 0;

        for (int i = len - 1; i >= 0; i--) {
            suffixSum += arr[i];

            if (maxSuffixSum < suffixSum) {
                maxSuffixSum = suffixSum;
            }
        }

        System.out.println("Max suffix sum: " + maxSuffixSum);
    }
}
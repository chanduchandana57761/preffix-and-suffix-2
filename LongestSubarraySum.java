public class LongestSubarraySum {
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 1, 1, 2, 3};
        int k = 4;
        int longestLength = 0;

        for (int start = 0; start < arr.length; start++) {
            int sum = 0;

            for (int end = start; end < arr.length; end++) {
                sum += arr[end];

                if (sum == k) {
                    int length = end - start + 1;

                    if (length > longestLength) {
                        longestLength = length;
                    }
                }
            }
        }

        System.out.println("Longest subarray length: " + longestLength);
    }
}
    


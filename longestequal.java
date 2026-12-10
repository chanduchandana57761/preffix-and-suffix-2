public class longestequal {
   
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 0};
        int longestLength = 0;

        for (int start = 0; start < arr.length; start++) {
            int zeros = 0;
            int ones = 0;

            for (int end = start; end < arr.length; end++) {
                if (arr[end] == 0) {
                    zeros++;
                } else {
                    ones++;
                }

                if (zeros == ones) {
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
    


public class CountSubarray {
  
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;
        int count = 0;

        for (int start = 0; start < arr.length; start++) {
            int xor = 0;

            for (int end = start; end < arr.length; end++) {
                xor ^= arr[end];

                if (xor == k) {
                    count++;
                }
            }
        }

        System.out.println("Number of subarrays with XOR " + k + ": " + count);
    }
}
    


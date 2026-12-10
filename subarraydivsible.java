public class subarraydivsible {
   
    public static void main(String[] args) {
        int[] arr = {4, 5, 0, -2, -3, 1};
        int k = 5;
        int count = 0;

        for (int start = 0; start < arr.length; start++) {
            int sum = 0;

            for (int end = start; end < arr.length; end++) {
                sum += arr[end];

                if (sum % k == 0) {
                    count++;
                }
            }
        }

        System.out.println("Number of subarrays divisible by " + k + ": " + count);
    }
}
    

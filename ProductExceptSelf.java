public class ProductExceptSelf {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] result = new int[arr.length];

        int prefixProduct = 1;
        for (int i = 0; i < arr.length; i++) {
            result[i] = prefixProduct;
            prefixProduct *= arr[i];
        }

        int suffixProduct = 1;
        for (int i = arr.length - 1; i >= 0; i--) {
            result[i] *= suffixProduct;
            suffixProduct *= arr[i];
        }

        for (int value : result) {
            System.out.print(value + " ");
        }
    }
}

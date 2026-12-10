class Equilbriumindex{
    public static void main(String[] args) {
         int[] arr = {10, 5, 5, 10, 5, 5, 10};

        int sum = 0;
        int leftsum = 0;
        int rightsum = 0;

        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        for(int i=0; i<arr.length; i++){
            rightsum = sum - leftsum - arr[i];
            if(leftsum == rightsum){
                System.out.println("Equilibrium index is: " + i);
            }
            leftsum += arr[i];

        }
    
    }
}
public class Maxpreffix {
    public static void main(String[] args){
        int []arr = {1, 4, 5, 6, 7};
        int len = arr.length;
        int maxprefix = Integer.MIN_VALUE;

        for(int i = 0; i< len; i++){
            int prefixsum = 0;
            prefixsum += arr[i];

            if(prefixsum > maxprefix){
                maxprefix = prefixsum;
            }

        }
        System.out.println("Maxprefix:" + maxprefix);
    }
     
}

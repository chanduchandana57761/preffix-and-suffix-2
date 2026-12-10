public class Minindex {
    public static void main(String[]args){
    int [] arr = {1, 2, 3, 4, 5};
    int len = arr.length;
    int minindex = -1;

    for(int k = 0; k < len -1; k++){
        int leftsum = 0;
        int rightsum = 0;
        
        minindex = k;
        for(int i = 0;i < len ; i++){
            if(minindex > i){
                leftsum += arr[i];
            }
            else if(minindex < i){
                rightsum += arr[i];
            }
        }
    }
    System.out.println("Minindex is: " + minindex);
    }   
}

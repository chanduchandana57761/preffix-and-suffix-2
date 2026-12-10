public class LeftRightsum {
    public static void main(String[] args){
        int [] arr = {1, 2, 3, 4, 6};
        int len = arr.length;
         
        for(int index = 0; index < len; index++){
            int LeftSum = 0;
            int RightSum = 0;
            for(int i = 0; i < len; i++){
                if(i < index){
                    LeftSum += arr[i];
                }else if(i > index){
                    RightSum += arr[i];
                }
            }
            System.out.println("Index: " + index + ", Left Sum: " + LeftSum + ", Right Sum: " + RightSum);
        }
    }
    
}

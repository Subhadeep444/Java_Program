package array;

public class linearSearch {

    public static int linearSe(int numbers[],int no){
        for (int i = 0; i < numbers.length ; i++) {
            if (numbers[i] == no) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int numbers[]={1,34,2,65,7,8,24,9};
        int key = 24;
        int num = linearSe(numbers,key);
        if(num ==-1){
            System.out.println("not found");
        }else{
        System.out.println("the key find in "+num+"th index");
        }
    }
}

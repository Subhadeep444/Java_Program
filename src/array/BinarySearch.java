package array;

public class BinarySearch {

    public static int binarySer(int numbers[], int key) {
        int start=0, end= numbers.length-1;
        while(start<=end){
            int mid = (start+end)/2;
            if (numbers[mid] == key) {
                return  mid;
            }
            if (numbers[mid] < key) {
                start  = mid+1;
            }if(numbers[mid]>key){
                end=mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,9,23,45,63};
        int key =4;
        int index = binarySer(numbers,key);
        if (index == -1) {
            System.out.println(" not found ");
        }else {
            System.out.println("the index is : "+index);
        }
    }
}

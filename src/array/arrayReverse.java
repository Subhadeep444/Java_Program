package array;

public class arrayReverse {

    public static void reverseArray(int numbers[]) {
        int temp=0;
        int first = 0;
        int last = numbers.length-1;

        while (first<last){
            temp = numbers[first];
            numbers[first]=numbers[last];
            numbers[last]=temp;

            first++;
            last--;

        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]+" ");
        }
    }

    public static void main(String[] args) {
        int numbers[]={2,43,599,1,89,9};

        reverseArray(numbers);
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.print(numbers[i]+" ");
//        }
    }
}

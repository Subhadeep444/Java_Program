package array;

public class subArrays {   // print sub arrays
                           //TC = 0(n^3)
    public static void printSubArrays(int numbers[]){ // (n(n+1))/2
        int count=0;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {

            for (int j = i; j < numbers.length ; j++) {

                for (int k = i; k <=j ; k++) {
                    System.out.print(numbers[k]+" ");
                    sum+=numbers[k];
                }
                System.out.print("\nthe sum : "+sum);
                if (sum > max) {
                    max = sum;
                }
                sum=0;
                count++;
                System.out.println();

            }

        }
        System.out.println("the max is : "+max);
        System.out.println("the total no of sub array is :"+count);

    }

    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};
        printSubArrays(numbers);
    }
}

package array;

public class arrayPairs {
    public static void pairsInArrays(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {

            for (int j = i+1; j < numbers.length ; j++) {
                System.out.print("( "+numbers[i]+" , "+numbers[j]+" )");
            }
            System.out.println();

        }

    }
    public static void main(String[] args) {
        int numbers[]={2,43,50,1,89,9};
        pairsInArrays(numbers);
    }
}

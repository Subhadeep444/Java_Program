package array;

public class maxSumKadanes {

    public static void maxSum(int numbers[]) {
        int currentSum = 0;
        int maxSum =Integer.MIN_VALUE;
        
        for (int i = 0; i < numbers.length; i++) {
            currentSum+=numbers[i];
            if (currentSum < 0) {
                currentSum=0;
            }
//            if (currentSum > maxSum) {
//                maxSum=currentSum;
//            }
            maxSum=Math.max(currentSum,maxSum);

        }
        System.out.println("the max is : "+maxSum);

    }

    public static void main(String[] args) {
        int numbers[]={-2,-3,4,-1,-2,1,5,-3};
        maxSum(numbers);
    }
}

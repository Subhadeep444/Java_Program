package array;

public class largestNo {

    public static int largestNumber(int no[]){
        int num = Integer.MIN_VALUE;
        for (int i = 0; i < no.length; i++) {
            if(no[i]>num){
                num = no[i];
            }
        }
        return num;
    }

    public static int smallestNumber(int no[]){
        int num = Integer.MAX_VALUE;
        for (int i = 0; i < no.length; i++) {
            if(no[i]<num){
                num = no[i];
            }
        }
        return num;
    }

    public static void main(String[] args) {
        int numbers[]={2,43,599,1,89,9};
        int lnum = largestNumber(numbers);
        System.out.println("the largest no is : "+lnum);
        int snum = smallestNumber(numbers);
        System.out.println("the smallest no is : "+snum);
    }
}

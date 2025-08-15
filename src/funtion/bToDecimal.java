package funtion;

public class bToDecimal {
    public static void binToDec(int n){
        int pow=0;
        int ln=0,dec=0;
        while (n>0){
            ln=n%10;
            dec=dec+(ln* (int)Math.pow(2,pow));
            pow++;
            n/=10;
        }
        System.out.println("the decimal no is : "+dec);
    }
    public static void decToBin(int n){
        int pow=0;
        int ln=0,bin=0;
        while (n>0){
            ln=n%2;
            bin=bin+(ln* (int)Math.pow(10,pow));
            pow++;
            n/=2;
        }
        System.out.println("the binary no is : "+bin);
    }
    public static void main(String[] args) {

//        binToDec(1010);
//        decToBin(10);

    }
}

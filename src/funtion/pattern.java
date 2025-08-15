package funtion;

public class pattern {
    public static void hollowRectangle(int row,int col) {
        //outer loop
        for (int i = 1; i <=row ; i++) {
            //inner loop
            for (int j = 1; j <=col ; j++) {
                //condition
                if (i==1 || i==row || j == 1 || j==col) {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }System.out.println();
        }
    }

    public static void invrtedPiramid(int n){
        for (int i = 1; i <=n ; i++) {
            //spaces
            for (int j = 1; j <=n-i ; j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void invertedNumbersPi(int n){
        for (int i = 1; i <=n ; i++) {
            //inner loop
            for (int j = 1; j <=n-i+1 ; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void floydTriangle(int n){
        int num=1;
        for (int i = 1; i <=n ; i++) {
            //inner loop
            for (int j = 1; j <=i ; j++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }

    public static void zeroOneTriangle(int n){
        for (int i = 1; i <=n ; i++) {

            for (int j = 1; j <=i ; j++) {
                if ((i+j)%2==0) {
                    System.out.print("1");
                }else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }

    public static void butterflyPa(int n) {
        for (int j =1; j<=n;j++){
            //star-j
            for (int i = 1; i <=j ; i++) {
                System.out.print("*");
            }
            //space-2*(n-j)
            for (int i = 1; i <=2*(n-j) ; i++) {
                System.out.print(" ");
            }
            //star - j
            for (int i = 1; i <=j ; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // reverse
        for (int j =n; j>=1;j--){
            //star-j
            for (int i = 1; i <=j ; i++) {
                System.out.print("*");
            }
            //space-2*(n-j)
            for (int i = 1; i <=2*(n-j) ; i++) {
                System.out.print(" ");
            }
            //star - j
            for (int i = 1; i <=j ; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void solidRombos(int n) { // provide n =5
        for (int i = 1; i <=n ; i++) {
            //inner
            //spaces
            for (int j = 1; j <n-i+1 ; j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 1; j <=n ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void hollowRombos(int n) {
        for (int i = 1; i <=n; i++) {
            //inner
            for (int j = 1; j <=n-i+1 ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <=n ; j++) {
                //condition
                if (i==1 || i==n || j == 1 || j==n) {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }System.out.println();
        }
    }

    public static void diamond(int n) { // n=4

        for (int i = 1; i <=n ; i++) {
            //space
            for (int j = 1; j <=n-i ; j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 1; j <=2*i-1 ; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
        for (int i = n; i >=1 ; i--) {
            //space
            for (int j = 1; j <=n-i ; j++) {
                System.out.print(" ");
            }
            //stars
            for (int j = 1; j <=2*i-1 ; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

//        hollowRectangle(4,5);
//        invrtedPiramid(4);
//        invertedNumbersPi(5);
//        floydTriangle(5);
//        zeroOneTriangle(5);
//        butterflyPa(4);
//        solidRombos(5);
//        hollowRombos(5);
        diamond(4);
    }
}

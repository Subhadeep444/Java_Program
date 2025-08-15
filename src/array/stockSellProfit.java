package array;

public class stockSellProfit {

    public static void stockProfit1(int number[]){
        int buyPrice= Integer.MAX_VALUE;
        int maxProfit=0;
        for (int i = 0; i < number.length; i++) {
            if (buyPrice < number[i]) {
                int profit = number[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }else{
                buyPrice=number[i];
            }
        }
        System.out.println("the profit is : "+maxProfit);
    }

    public static void stockProfit(int number[]) {
        int buyPrice= Integer.MAX_VALUE;
        int maxProfit=Integer.MIN_VALUE;
        for (int i = 0; i < number.length; i++) {
            buyPrice=Math.min(buyPrice, number[i]);
            int profitLoss = number[i]-buyPrice;
            maxProfit=Math.max(maxProfit, profitLoss);
        }
        if (maxProfit>0) {
            System.out.println("the profit is : "+maxProfit);
        }else{
            System.out.println(0);
        }
    }

    public static void main(String[] args) {
        int number[]={7,1,5,3,6,4};
        stockProfit(number);
        stockProfit1(number);

    }
    
}

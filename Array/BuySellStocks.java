public class BuySellStocks {

    public static int buysellStock(int price[]) {
        int maxprofit = 0;
        int buyPrice = Integer.MAX_VALUE;

        for(int i=0; i<price.length; i++) {
            if(buyPrice < price[i]) { // price = selling price or current price
                int profit  = price[i] - buyPrice;
                maxprofit = Math.max(maxprofit , profit);
            }else {
                buyPrice = price[i];
            }
        }
        return  maxprofit;
    }
    public static void main(String[] args) {
        int price[] = {7,1,5,3,6,4};
        System.out.println(buysellStock(price));
    }
}

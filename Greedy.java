import java.util.Arrays;
class MaxChocolates {
    public static void main(String[] args) {
        int[] prices = {3, 10, 6, 2, 1};
        int money = 10;
        Arrays.sort(prices);
        int count = 0;
        for (int price : prices) {
            if (money >= price) {
                money -= price;
                count++;
            } else {
                break;
            }
        }
        System.out.println("Maximum chocolates you can buy = " + count);
        System.out.println("MONEY LEFT AFTER BUYING : " + money);
    }
}

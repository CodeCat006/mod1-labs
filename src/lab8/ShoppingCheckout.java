package lab8;
import java.util.Queue;
import java.util.LinkedList;
public class ShoppingCheckout {
private static Queue<ShoppingBasket> baskets = new LinkedList<>();
	public static void main(String[] args) {
		ShoppingBasket basket1 = new ShoppingBasket();
		basket1.add(new ShoppingBasketItem("Bread", 2, 1.50));
		basket1.add(new ShoppingBasketItem("Milk", 2, 2));
		basket1.add(new ShoppingBasketItem("Steak", 3, 8));
ShoppingBasket basket2 = new ShoppingBasket();
basket2.add(new ShoppingBasketItem("Broccoli", 1, 0.9));
basket2.add(new ShoppingBasketItem("Cake", 1, 5));
baskets.add(basket1);
baskets.add(basket2);
processBaskets();
	}
public static void processBaskets() {
while (baskets.isEmpty() == false) {
	ShoppingBasket basket = baskets.poll();
	System.out.println("Processing shopping basket:");

	for (ShoppingBasketItem item : basket.getItems()) {
	    System.out.println(item.getDetails());
	}

	System.out.println();
	
}

}


}

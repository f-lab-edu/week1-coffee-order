package cafe;

import java.util.ArrayList;

public class OrderItem {
	private ArrayList<String> drinkList = new ArrayList<String>();
	private ArrayList<Integer> totalPriceList = new ArrayList<Integer>();
	private ArrayList<Integer> amountList = new ArrayList<Integer>();

	public void addOrderItem(int order, String drink, int price, int amount) {
		if (order == -1) {
			drinkList.add(drink);
			totalPriceList.add(price * amount);
			amountList.add(amount);
		} else {
			int prePrice = totalPriceList.get(order);
			int preAmount = amountList.get(order);
			totalPriceList.set(order, prePrice + price * amount);
			amountList.set(order, preAmount + amount);
		}
	}

	public int getTotalPrice() {

		int totalPrice = 0;

		for (Integer price : totalPriceList) {
			totalPrice += price;
		}

		return totalPrice;
	}

	public ArrayList<String> getDrinkList() {
		return this.drinkList;
	}

	public ArrayList<Integer> getTotalPriceList() {
		return this.totalPriceList;
	}

	public ArrayList<Integer> getAmountList() {
		return this.amountList;
	}

}

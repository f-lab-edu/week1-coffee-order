package cafe;

public class Order {
	private int[] orderList;

	public void setOrderList(int size) {
		orderList = new int[size];
		for (int i = 0; i < size; i++) {
			orderList[i] = -1;
		}
	}

	public void setOrder(int menuNumber, int order) {
		if (orderList[menuNumber] == -1) {
			orderList[menuNumber] = order;
		}
	}

	public int getOrder(int menuNumber) {
		return orderList[menuNumber];
	}
}

package cafe;

import java.util.Scanner;

public class Application {

	public void run() {

		OrderItem orderItem = new OrderItem();
		InputView inputView = new InputView();
		OutputView outputView = new OutputView();
		Order order = new Order();
		Scanner sc = new Scanner(System.in);
		int menuNumber = 0;
		int menuAmount = 0;

		CoffeeMenu[] coffeeMenu = {
			new CoffeeMenu("아메리카노", 4000),
			new CoffeeMenu("카페라떼", 4500),
			new CoffeeMenu("바닐라라떼", 5000),
			new CoffeeMenu("카라멜마끼아또", 5500),
			new CoffeeMenu("초코라떼", 5000),
		};

		outputView.setMenu(coffeeMenu[0].getDrink(), coffeeMenu[0].getPrice());
		outputView.setMenu(coffeeMenu[1].getDrink(), coffeeMenu[1].getPrice());
		outputView.setMenu(coffeeMenu[2].getDrink(), coffeeMenu[2].getPrice());
		outputView.setMenu(coffeeMenu[3].getDrink(), coffeeMenu[3].getPrice());
		outputView.setMenu(coffeeMenu[4].getDrink(), coffeeMenu[4].getPrice());

		order.setOrderList(coffeeMenu.length);

		while (true) {

			outputView.printMenu();

			menuNumber = inputView.getMenuNumber(sc);
			menuAmount = inputView.getMenuAmount();

			orderItem.addOrderItem(order.getOrder(menuNumber - 1),
				coffeeMenu[menuNumber - 1].getDrink(),
				coffeeMenu[menuNumber - 1].getPrice(), menuAmount);
			order.setOrder(menuNumber - 1, orderItem.getDrinkList().size() - 1);
			outputView.printCurrent();

			outputView.printOrderList(orderItem.getDrinkList(),
				orderItem.getTotalPriceList(),
				orderItem.getAmountList());
			outputView.printCurrentTotalPrice(orderItem.getTotalPrice());

			boolean extraOrder = inputView.getExtraOrder();

			if (!extraOrder) {
				outputView.printFinal();
				outputView.printOrderList(orderItem.getDrinkList(),
					orderItem.getTotalPriceList(),
					orderItem.getAmountList());
				outputView.printfinalTotalPrice(orderItem.getTotalPrice());
				break;
			}

		}
	}

	public static void main(String[] args) {

		Application application = new Application();
		application.run();

	}
}

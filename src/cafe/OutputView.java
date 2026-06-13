package cafe;

import java.util.ArrayList;

public class OutputView {
	private ArrayList<String> menuList = new ArrayList<String>();
	private String currentOrder = "== 현재 주문 내역 ==";
	private String finalOrder = "== 최종 주문 내역 ==";
	private String menuStr = "== 메뉴판 ==";
	private String endStr = "이용해 주셔서 감사합니다.";

	public void setMenu(String drink, int price) {

		menuList.add(String.format("%s - %d원", drink, price));
	}

	public void printMenu() {
		System.out.println(menuStr);

		for (int i = 0; i < this.menuList.size(); i++) {
			System.out.print(String.format("%d. ", i + 1));
			System.out.println(menuList.get(i));
		}
		System.out.println();

	}

	public void printCurrent() {
		System.out.println(currentOrder);
	}

	public void printFinal() {
		System.out.println(finalOrder);
	}

	public void printOrderList(ArrayList<String> drinkList, ArrayList<Integer> priceList,
		ArrayList<Integer> amountList) {

		for (int i = 0; i < drinkList.size(); i++) {
			String drink = drinkList.get(i);
			int amount = amountList.get(i);
			int totalPrice = priceList.get(i);

			System.out.println(String.format("%s, %d개 - %d원", drink, amount, totalPrice));
		}
	}

	public void printCurrentTotalPrice(int totalPrice) {
		System.out.println(String.format("총 금액: %d원", totalPrice));
		System.out.println();

	}

	public void printfinalTotalPrice(int totalPrice) {
		System.out.println(String.format("총 결제 금액: %d원", totalPrice));
		System.out.println(endStr);
	}

}

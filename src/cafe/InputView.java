package cafe;

import java.util.Scanner;

public class InputView {

	public int inputMenuNumber() {
		Scanner sc = new Scanner(System.in);
		int menuNumber = 0;
		if (sc.hasNextInt()) {
			menuNumber = sc.nextInt();
		} else {
			throw new IllegalArgumentException("올바른 메뉴 번호를 입력하세요.");
		}
		if (menuNumber < 1 || menuNumber > 5) {
			throw new IllegalArgumentException("메뉴 번호는 1 이상 5개 이하만 주문할 수 있습니다..");
		}
		return menuNumber;
	}

	public int getMenuNumber(Scanner sc) {

		int menuNumber = 0;
		while (true) {
			System.out.println("주문할 메뉴 번호를 입력하세요.");
			try {
				menuNumber = inputMenuNumber();
				System.out.println();
				break;
			} catch (IllegalArgumentException e) {
				System.out.println(String.format("\n[ERROR] %s\n", e.getMessage()));
			}
		}
		return menuNumber;
	}

	public int inputMenuAmount() {
		Scanner sc = new Scanner(System.in);
		int menuAmount = 0;

		if (sc.hasNextInt()) {
			menuAmount = sc.nextInt();
		} else {
			throw new IllegalArgumentException("올바른 수량을 입력하세요.");
		}
		if (menuAmount < 1 || menuAmount > 10) {
			throw new IllegalArgumentException("수량은 1개 이상 10개 이하만 주문할 수 있습니다..");
		}
		return menuAmount;
	}

	public int getMenuAmount() {

		int menuAmount = 0;
		while (true) {
			System.out.println("수량을 입력하세요.");
			try {
				menuAmount = inputMenuAmount();
				System.out.println();
				break;
			} catch (IllegalArgumentException e) {
				System.out.println(String.format("\n[ERROR] %s\n", e.getMessage()));
			}
		}

		return menuAmount;
	}

	public boolean inputExtraOrder() {

		Scanner sc = new Scanner(System.in);

		String str = sc.nextLine();

		if (str.length() != 1) {
			throw new IllegalArgumentException("추가 주문 여부는 y 또는 n으로 입력하세요.");
		}

		char checkOrder = str.charAt(0);
		checkOrder = Character.toLowerCase(checkOrder);

		if (checkOrder == 'y') {
			return true;
		} else if (checkOrder == 'n') {
			return false;
		} else {
			throw new IllegalArgumentException("추가 주문 여부는 y 또는 n으로 입력하세요.");
		}

	}

	public boolean getExtraOrder() {

		boolean extraOrder = false;
		while (true) {
			System.out.println("추가 주문을 하시겠습니까? (y/n)");
			try {
				extraOrder = inputExtraOrder();
				System.out.println();
				break;
			} catch (IllegalArgumentException e) {
				System.out.println(String.format("\n[ERROR] %s\n", e.getMessage()));
			}
		}
		return extraOrder;
	}
}

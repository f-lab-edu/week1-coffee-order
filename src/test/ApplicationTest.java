package test;

import java.io.ByteArrayInputStream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import cafe.InputView;
import cafe.Order;
import cafe.OrderItem;

public class ApplicationTest {

	@Test
	@DisplayName("메뉴 번호가 숫자가 아니면 예외 처리")
	void invalidMenuType() {
		InputView inputView = new InputView();
		String input = "a";
		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
			inputView.inputMenuNumber();
		});
		assertEquals("올바른 메뉴 번호를 입력하세요.", exception.getMessage());

	}

	@Test
	@DisplayName("수량 초과 시 예외 처리")
	void invalidMenuNumber() {
		InputView inputView = new InputView();
		String input = "11";
		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
			inputView.inputMenuAmount();
		});
		assertEquals("수량은 1개 이상 10개 이하만 주문할 수 있습니다..", exception.getMessage());

	}

	@Test
	@DisplayName("추가 주문 여부가 올바른지 검증하는 기능")
	void invalidExtraOrder() {
		InputView inputView = new InputView();
		String input = "v";
		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
			inputView.inputExtraOrder();
		});
		assertEquals("추가 주문 여부는 y 또는 n으로 입력하세요.", exception.getMessage());

	}

	@Test
	@DisplayName("주문 금액을 계산하는 기능")
	void validTotalPrice() {
		OrderItem orderItem = new OrderItem();
		Order order = new Order();
		order.setOrderList(5);

		orderItem.addOrderItem(order.getOrder(0), "아메리카노", 100, 2);
		order.setOrder(0, orderItem.getDrinkList().size() - 1);

		orderItem.addOrderItem(order.getOrder(1), "라떼", 200, 2);
		order.setOrder(1, orderItem.getDrinkList().size() - 1);

		assertEquals(600, orderItem.getTotalPrice());
	}

	@Test
	@DisplayName("같은 메뉴를 여러 번 주문했을 때 수량이 합산되는 기능")
	void validMenu() {
		OrderItem orderItem = new OrderItem();
		Order order = new Order();
		order.setOrderList(5);

		orderItem.addOrderItem(order.getOrder(0), "아메리카노", 100, 2);
		order.setOrder(0, orderItem.getDrinkList().size() - 1);

		orderItem.addOrderItem(order.getOrder(0), "아메리카노", 100, 2);
		order.setOrder(0, orderItem.getDrinkList().size() - 1);

		assertEquals(400, orderItem.getTotalPrice());

	}
}

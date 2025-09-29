package atm.service.impl;

import atm.service.ReceiptPrinter;

public class ConsoleReceiptPrinter implements ReceiptPrinter {
	@Override
	public void print(String content) {
		System.out.println("[Receipt]\n" + content);
	}
}

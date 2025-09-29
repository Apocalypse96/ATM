package atm.service.impl;

import atm.domain.Card;
import atm.service.CardReader;

public class SimpleCardReader implements CardReader {
	@Override
	public void retain(Card card) {
		System.out.println("[CardReader] Card retained: " + card.getCardNumber());
	}

	@Override
	public void eject(Card card) {
		System.out.println("[CardReader] Card ejected: " + card.getCardNumber());
	}
}

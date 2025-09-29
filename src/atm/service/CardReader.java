package atm.service;

import atm.domain.Card;

public interface CardReader {
	void retain(Card card);
	void eject(Card card);
}

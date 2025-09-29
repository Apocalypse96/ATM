package atm.state;

import atm.domain.Card;

public interface ATMState {
	void onEnter();
	void insertCard(Card card);
	void ejectCard();
	void enterPin(String pin);
	void selectBalance();
	void withdraw(int amountCents);
	void deposit(int amountCents);
}

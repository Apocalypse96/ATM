package atm.state;

import atm.ATM;
import atm.domain.Card;

public class IdleState implements ATMState {
	private final ATM atm;

	public IdleState(ATM atm) { this.atm = atm; }

	@Override public void onEnter() { atm.getScreen().show("ATM ready. Please insert your card."); }

	@Override public void insertCard(Card card) {
		atm.setCurrentCard(card);
		atm.getScreen().show("Card inserted: " + card.getCardNumber());
		atm.setState(new HasCardState(atm));
	}

	@Override public void ejectCard() { atm.getScreen().show("No card to eject."); }
	@Override public void enterPin(String pin) { atm.getScreen().show("Insert card first."); }
	@Override public void selectBalance() { atm.getScreen().show("Insert card first."); }
	@Override public void withdraw(int amountCents) { atm.getScreen().show("Insert card first."); }
	@Override public void deposit(int amountCents) { atm.getScreen().show("Insert card first."); }
}

package atm.state;

import atm.ATM;
import atm.domain.Card;

public class OutOfServiceState implements ATMState {
	private final ATM atm;

	public OutOfServiceState(ATM atm) { this.atm = atm; }

	@Override public void onEnter() { atm.getScreen().show("ATM is out of service."); }

	@Override public void insertCard(Card card) { atm.getScreen().show("ATM unavailable."); }
	@Override public void ejectCard() { atm.getScreen().show("ATM unavailable."); }
	@Override public void enterPin(String pin) { atm.getScreen().show("ATM unavailable."); }
	@Override public void selectBalance() { atm.getScreen().show("ATM unavailable."); }
	@Override public void withdraw(int amountCents) { atm.getScreen().show("ATM unavailable."); }
	@Override public void deposit(int amountCents) { atm.getScreen().show("ATM unavailable."); }
}

package atm.state;

import atm.ATM;
import atm.domain.Card;

public class HasCardState implements ATMState {
	private final ATM atm;
	private int pinAttempts = 0;
	private static final int MAX_PIN_ATTEMPTS = 3;

	public HasCardState(ATM atm) { this.atm = atm; }

	@Override public void onEnter() { atm.getScreen().show("Please enter your PIN."); }

	@Override public void insertCard(Card card) { atm.getScreen().show("Card already inserted."); }

	@Override public void ejectCard() {
		atm.getScreen().show("Ejecting card...");
		atm.getCardReader().eject(atm.getCurrentCard());
		atm.setCurrentCard(null);
		atm.setState(new IdleState(atm));
	}

	@Override public void enterPin(String pin) {
		Card card = atm.getCurrentCard();
		if (card == null) { atm.getScreen().show("No card detected."); atm.setState(new IdleState(atm)); return; }
		boolean valid = atm.getBankService().validatePin(card.getLinkedAccountNumber(), pin);
		if (valid) {
			atm.setAuthenticatedAccountNumber(card.getLinkedAccountNumber());
			atm.getScreen().show("PIN accepted.");
			atm.setState(new AuthenticatedState(atm));
		} else {
			pinAttempts++;
			atm.getScreen().show("Invalid PIN. Attempts: " + pinAttempts + "/" + MAX_PIN_ATTEMPTS);
			if (pinAttempts >= MAX_PIN_ATTEMPTS) {
				atm.getScreen().show("Card retained due to too many failed attempts.");
				atm.getCardReader().retain(card);
				atm.setCurrentCard(null);
				atm.setState(new IdleState(atm));
			}
		}
	}

	@Override public void selectBalance() { atm.getScreen().show("Enter PIN first."); }
	@Override public void withdraw(int amountCents) { atm.getScreen().show("Enter PIN first."); }
	@Override public void deposit(int amountCents) { atm.getScreen().show("Enter PIN first."); }
}

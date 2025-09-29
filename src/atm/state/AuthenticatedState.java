package atm.state;

import atm.ATM;
import atm.domain.Account;
import atm.domain.Card;

public class AuthenticatedState implements ATMState {
	private final ATM atm;

	public AuthenticatedState(ATM atm) { this.atm = atm; }

	@Override public void onEnter() { atm.getScreen().show("Select operation: balance / withdraw / deposit / eject"); }

	@Override public void insertCard(Card card) { atm.getScreen().show("Card already inserted."); }

	@Override public void ejectCard() {
		atm.getScreen().show("Ejecting card...");
		atm.getCardReader().eject(atm.getCurrentCard());
		atm.setCurrentCard(null);
		atm.setAuthenticatedAccountNumber(null);
		atm.setState(new IdleState(atm));
	}

	@Override public void enterPin(String pin) { atm.getScreen().show("Already authenticated."); }

	@Override public void selectBalance() {
		String accNum = atm.getAuthenticatedAccountNumber();
		Account acc = atm.getBankService().getAccount(accNum);
		atm.getScreen().show("Balance: $" + (acc.getBalanceCents() / 100.0));
	}

	@Override public void withdraw(int amountCents) {
		if (amountCents <= 0) { atm.getScreen().show("Invalid amount."); return; }
		String accNum = atm.getAuthenticatedAccountNumber();
		Account acc = atm.getBankService().getAccount(accNum);
		if (acc == null) { atm.getScreen().show("Account not found."); return; }
		if (!acc.debit(amountCents)) { atm.getScreen().show("Insufficient funds."); return; }
		if (!atm.canDispense(amountCents)) { atm.getScreen().show("ATM cannot dispense requested amount."); acc.credit(amountCents); return; }
		atm.getCashDispenser().dispense(amountCents);
		atm.deductCash(amountCents);
		atm.getBankService().updateAccount(acc);
		atm.getReceiptPrinter().print("Withdrawal: $" + (amountCents / 100.0));
		atm.getScreen().show("Withdrawal successful.");
	}

	@Override public void deposit(int amountCents) {
		if (amountCents <= 0) { atm.getScreen().show("Invalid amount."); return; }
		String accNum = atm.getAuthenticatedAccountNumber();
		Account acc = atm.getBankService().getAccount(accNum);
		if (acc == null) { atm.getScreen().show("Account not found."); return; }
		acc.credit(amountCents);
		atm.addCash(amountCents);
		atm.getBankService().updateAccount(acc);
		atm.getReceiptPrinter().print("Deposit: $" + (amountCents / 100.0));
		atm.getScreen().show("Deposit successful.");
	}
}

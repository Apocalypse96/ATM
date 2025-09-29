package atm.domain;

public class Account {
	private final String accountNumber;
	private final String pin;
	private int balanceCents;

	public Account(String accountNumber, String pin, int balanceCents) {
		this.accountNumber = accountNumber;
		this.pin = pin;
		this.balanceCents = balanceCents;
	}

	public String getAccountNumber() { return accountNumber; }
	public String getPin() { return pin; }
	public int getBalanceCents() { return balanceCents; }

	public void credit(int amountCents) { this.balanceCents += amountCents; }
	public boolean debit(int amountCents) {
		if (amountCents <= balanceCents) {
			this.balanceCents -= amountCents;
			return true;
		}
		return false;
	}
}

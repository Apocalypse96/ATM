package atm.service;

public interface CashDispenser {
	boolean canDispense(int amountCents);
	void dispense(int amountCents);
}

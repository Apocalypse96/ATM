package atm.service.impl;

import atm.service.CashDispenser;

public class SimpleCashDispenser implements CashDispenser {
	private int cashAvailable;

	public SimpleCashDispenser(int initialCash) {
		this.cashAvailable = initialCash;
	}

	@Override
	public boolean canDispense(int amountCents) {
		return amountCents > 0 && cashAvailable >= amountCents;
	}

	@Override
	public void dispense(int amountCents) {
		if (!canDispense(amountCents)) throw new IllegalStateException("Cannot dispense requested amount");
		cashAvailable -= amountCents;
		System.out.println("[Dispenser] Dispensed: " + (amountCents / 100.0));
	}
}

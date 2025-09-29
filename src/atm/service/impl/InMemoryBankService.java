package atm.service.impl;

import java.util.HashMap;
import java.util.Map;

import atm.domain.Account;
import atm.service.BankService;

public class InMemoryBankService implements BankService {
	private final Map<String, Account> accounts = new HashMap<>();

	public void seed(Account account) {
		accounts.put(account.getAccountNumber(), account);
	}

	@Override
	public boolean validatePin(String accountNumber, String pin) {
		Account acc = accounts.get(accountNumber);
		return acc != null && acc.getPin().equals(pin);
	}

	@Override
	public Account getAccount(String accountNumber) {
		return accounts.get(accountNumber);
	}

	@Override
	public void updateAccount(Account account) {
		accounts.put(account.getAccountNumber(), account);
	}
}

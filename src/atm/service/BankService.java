package atm.service;

import atm.domain.Account;

public interface BankService {
	boolean validatePin(String accountNumber, String pin);
	Account getAccount(String accountNumber);
	void updateAccount(Account account);
}

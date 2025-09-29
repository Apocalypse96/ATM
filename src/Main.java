import atm.ATM;
import atm.domain.Account;
import atm.domain.Card;
import atm.service.*;
import atm.service.impl.*;

public class Main {
	public static void main(String[] args) {
		BankService bank = new InMemoryBankService();
		// Seed demo account: accountNumber=ACC123, pin=1234, balance=50_000 cents ($500)
		((InMemoryBankService) bank).seed(new Account("ACC123", "1234", 50_000));

		Card demoCard = new Card("CARD-0001", "ACC123");

		CardReader cardReader = new SimpleCardReader();
		CashDispenser dispenser = new SimpleCashDispenser(100_000); // $1000 cash in ATM
		Screen screen = new ConsoleScreen();
		Keypad keypad = new SimulatedKeypad("1234");
		ReceiptPrinter printer = new ConsoleReceiptPrinter();

		ATM atm = new ATM(bank, cardReader, dispenser, screen, keypad, printer, 100_000);

		screen.show("--- DEMO: Balance inquiry, withdrawal, deposit ---");
		atm.insertCard(demoCard);
		atm.enterPin("1234");
		atm.selectBalance();
		atm.withdraw(20_00); // $20.00
		atm.selectBalance();
		atm.deposit(10_00); // $10.00
		atm.selectBalance();
		atm.ejectCard();

		screen.show("--- DEMO: Wrong PIN flow ---");
		atm.insertCard(demoCard);
		atm.enterPin("9999");
		atm.ejectCard();

		screen.show("--- DEMO COMPLETE ---");
	}
}

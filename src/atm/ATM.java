package atm;

import atm.domain.Card;
import atm.service.*;
import atm.state.*;

public class ATM {
	private ATMState state;
	private final BankService bankService;
	private final CardReader cardReader;
	private final CashDispenser cashDispenser;
	private final Screen screen;
	private final Keypad keypad;
	private final ReceiptPrinter receiptPrinter;
	private int cashReserve;

	private Card currentCard;
	private String authenticatedAccountNumber;

	public ATM(
			BankService bankService,
			CardReader cardReader,
			CashDispenser cashDispenser,
			Screen screen,
			Keypad keypad,
			ReceiptPrinter receiptPrinter,
			int initialCashReserve
	) {
		this.bankService = bankService;
		this.cardReader = cardReader;
		this.cashDispenser = cashDispenser;
		this.screen = screen;
		this.keypad = keypad;
		this.receiptPrinter = receiptPrinter;
		this.cashReserve = initialCashReserve;
		this.state = new IdleState(this);
		this.state.onEnter();
	}

	public void setState(ATMState newState) {
		this.state = newState;
		this.state.onEnter();
	}

	public void insertCard(Card card) { state.insertCard(card); }
	public void ejectCard() { state.ejectCard(); }
	public void enterPin(String pin) { state.enterPin(pin); }
	public void selectBalance() { state.selectBalance(); }
	public void withdraw(int amountCents) { state.withdraw(amountCents); }
	public void deposit(int amountCents) { state.deposit(amountCents); }

	// Accessors for states
	public BankService getBankService() { return bankService; }
	public CardReader getCardReader() { return cardReader; }
	public CashDispenser getCashDispenser() { return cashDispenser; }
	public Screen getScreen() { return screen; }
	public Keypad getKeypad() { return keypad; }
	public ReceiptPrinter getReceiptPrinter() { return receiptPrinter; }

	public int getCashReserve() { return cashReserve; }
	public void addCash(int amount) { this.cashReserve += amount; }
	public boolean canDispense(int amount) { return cashReserve >= amount && cashDispenser.canDispense(amount); }
	public void deductCash(int amount) { this.cashReserve -= amount; }

	public Card getCurrentCard() { return currentCard; }
	public void setCurrentCard(Card currentCard) { this.currentCard = currentCard; }
	public String getAuthenticatedAccountNumber() { return authenticatedAccountNumber; }
	public void setAuthenticatedAccountNumber(String authenticatedAccountNumber) { this.authenticatedAccountNumber = authenticatedAccountNumber; }
}

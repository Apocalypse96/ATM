package atm.domain;

public class Card {
	private final String cardNumber;
	private final String linkedAccountNumber;

	public Card(String cardNumber, String linkedAccountNumber) {
		this.cardNumber = cardNumber;
		this.linkedAccountNumber = linkedAccountNumber;
	}

	public String getCardNumber() { return cardNumber; }
	public String getLinkedAccountNumber() { return linkedAccountNumber; }
}

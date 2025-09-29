package atm.service.impl;

import atm.service.Keypad;

public class SimulatedKeypad implements Keypad {
	private final String input;

	public SimulatedKeypad(String input) {
		this.input = input;
	}

	@Override
	public String readInput() {
		return input;
	}
}

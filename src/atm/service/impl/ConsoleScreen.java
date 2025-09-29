package atm.service.impl;

import atm.service.Screen;

public class ConsoleScreen implements Screen {
	@Override
	public void show(String message) {
		System.out.println("[Screen] " + message);
	}
}

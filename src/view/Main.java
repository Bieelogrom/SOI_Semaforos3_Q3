package view;

import java.util.Random;

import controller.ThreadSaqueDeposito;

public class Main {
	public static void main(String[] args) {
		Random rnd = new Random();
		
		for(int i = 1; i <= 20; i++) {
			ThreadSaqueDeposito tsd = new ThreadSaqueDeposito(rnd.nextInt(1200), rnd.nextDouble((1000 - 200) + 1) + 1000, rnd.nextDouble((1000 - 200) + 1) + 1000);
			tsd.start();
		}
	}
}

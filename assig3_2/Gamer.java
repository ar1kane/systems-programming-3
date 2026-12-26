// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_2;

public class Gamer extends Thread {
	private int goodFlipsCounter = 0;
	private GamePlay game;

	public Gamer(GamePlay game) {
		this.game = game;
	}

	public void play() {
		while (!isInterrupted() && game.getNumOfRounds() < 10) {
			if (game.flipCoin()) {
				goodFlipsCounter++;
			}
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				break;
			}
		}
	}

	@Override
	public void run() {
		play();
	}

	public int getScore() {
		return goodFlipsCounter;
	}
}

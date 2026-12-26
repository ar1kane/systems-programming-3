// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_2;

public class Judge extends Thread {
	private GamePlay game;

	public Judge(GamePlay game) {
		this.game = game;
	}

	@Override
	public void run() {
		while (!isInterrupted()) {
			game.makeCoinAvail(false);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				break;
			}

			game.makeCoinAvail(true);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				break;
			}
		}
	}
}

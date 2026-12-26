// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_2;

public class GamePlay {
	private boolean coin_available_ = false;
	private int rounds_counter_ = 0;

	public synchronized void makeCoinAvail(boolean val) {
		coin_available_ = val;
		if (val) {
			notifyAll();
		}
	}

	public synchronized boolean flipCoin() {
		while (!coin_available_) {
			System.out.println(Thread.currentThread().getName() + " is waiting for coin");
			try {
				wait();
			} catch (InterruptedException e) {
				return false;
			}
		}

		System.out.println(Thread.currentThread().getName() + " is flipping coin");
		coin_available_ = false;
		rounds_counter_++;
		int res = (int) (Math.random() * 2);
		coin_available_ = true;
		notifyAll();

		if (res == 1) {
			return true;
		}
		return false;
	}

	public synchronized int getNumOfRounds() {
		return rounds_counter_;
	}
}

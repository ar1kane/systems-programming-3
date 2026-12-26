// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_2;

public class Main {
	public static void main(String[] args) {
		GamePlay game = new GamePlay();
		Gamer p1 = new Gamer(game);
		Gamer p2 = new Gamer(game);
		Judge judge = new Judge(game);

		p1.start();
		p2.start();
		judge.start();

		try {
			p1.join();
			p2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		judge.interrupt();

		if (p1.getScore() > p2.getScore()) {
			System.out.println("player 1 wins");
		} else if (p2.getScore() > p1.getScore()) {
			System.out.println("player 2 wins");
		} else {
			System.out.println("tie");
		}
	}
}

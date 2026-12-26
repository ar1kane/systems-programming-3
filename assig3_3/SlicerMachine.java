// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_3;

public class SlicerMachine {

	int numOfCucumbers = 0;
	int numOfTomatoes = 0;
	int numOfOnions = 0;
	int numOfPreparedSalads = 0;

	final int cucumbersNeededForOneSalad = 5;
	final int tomatoesNeededForOneSalad = 3;
	final int onionsNeededForOneSalad = 1;

	synchronized void addOneCucumber() {
		while (numOfCucumbers >= cucumbersNeededForOneSalad) {
			try {
				wait();
			} catch (InterruptedException e) {
				return;
			}
		}
		System.out.println("adding one cucumber to the machine");
		numOfCucumbers++;
		if (numOfOnions >= onionsNeededForOneSalad && numOfCucumbers >= cucumbersNeededForOneSalad
				&& numOfTomatoes >= tomatoesNeededForOneSalad) {
			notifyAll();
		}
	}

	synchronized void addOneOnion() {
		while (numOfOnions >= onionsNeededForOneSalad) {
			try {
				wait();
			} catch (InterruptedException e) {
				return;
			}
		}
		System.out.println("adding one onion to the machine");
		numOfOnions++;
		if (numOfOnions >= onionsNeededForOneSalad && numOfCucumbers >= cucumbersNeededForOneSalad
				&& numOfTomatoes >= tomatoesNeededForOneSalad) {
			notifyAll();
		}
	}

	synchronized void addOneTomato() {
		while (numOfTomatoes >= tomatoesNeededForOneSalad) {
			try {
				wait();
			} catch (InterruptedException e) {
				return;
			}
		}
		System.out.println("adding one tomato to the machine");
		numOfTomatoes++;
		if (numOfOnions >= onionsNeededForOneSalad && numOfCucumbers >= cucumbersNeededForOneSalad
				&& numOfTomatoes >= tomatoesNeededForOneSalad) {
			notifyAll();
		}
	}

	synchronized void sliceVegetables() {
		while ((numOfOnions < onionsNeededForOneSalad) || (numOfCucumbers < cucumbersNeededForOneSalad)
				|| (numOfTomatoes < tomatoesNeededForOneSalad)) {
			try {
				wait();
			} catch (InterruptedException e) {
				return;
			}
		}
		makeNewSalad();
	}

	private void makeNewSalad() {
		System.out.println("== preparing one more salad ==");
		numOfPreparedSalads++;
		numOfTomatoes = numOfTomatoes - tomatoesNeededForOneSalad;
		numOfCucumbers = numOfCucumbers - cucumbersNeededForOneSalad;
		numOfOnions = numOfOnions - onionsNeededForOneSalad;
		notifyAll();
	}

	synchronized int getNumOfPreparedSalads() {
		return numOfPreparedSalads;
	}

}

// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_3;

public class SlicerThread extends Thread {
	private SlicerMachine machine;
	private int numOfSalads;

	public SlicerThread(SlicerMachine machine, int numOfSalads) {
		this.machine = machine;
		this.numOfSalads = numOfSalads;
	}

	@Override
	public void run() {
		while (machine.getNumOfPreparedSalads() < numOfSalads) {
			machine.sliceVegetables();
		}
	}
}

// Ilan Lashinker - ID: 324946839
// Darii Sandalov - ID: 345975858
package assig3_3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

		SlicerMachine machine = new SlicerMachine();
		CucumbersThread cucumbers = new CucumbersThread(machine, numOfSaladsToPrepare);
		TomatoesThread tomatoes = new TomatoesThread(machine, numOfSaladsToPrepare);
		OnionThread onions = new OnionThread(machine, numOfSaladsToPrepare);
		SlicerThread slicer = new SlicerThread(machine, numOfSaladsToPrepare);

		cucumbers.start();
		tomatoes.start();
		onions.start();
		slicer.start();

		try {
			slicer.join();
			cucumbers.interrupt();
			tomatoes.interrupt();
			onions.interrupt();
			cucumbers.join();
			tomatoes.join();
			onions.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Done");
		scan.close();
	}

}

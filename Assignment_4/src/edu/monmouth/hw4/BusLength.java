package edu.monmouth.hw4;

import java.util.Comparator;
import edu.monmouth.vehicle.Bus;

public class BusLength implements Comparator<Bus> {

	@Override
	public int compare(Bus bus1, Bus bus2) {
		System.out.println("BusLength compare() invoked: " + bus1 + " compared to " + bus2);

		return Integer.compare(bus2.getBusLength(), bus1.getBusLength());
	}

}

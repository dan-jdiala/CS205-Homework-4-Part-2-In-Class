package edu.monmouth.hw4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.PriorityQueue;
import java.util.Properties;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import edu.monmouth.vehicle.*;

public class HW4 {

	public static void main(String[] args) {

		Properties props = init(args);

		System.out.println("\n---- Verifying equals(), compareTo() and hashCode() are consistent ----");
		verifyVehicles();

		String dataFile = getProperty(props, HW4Constants.DATAFILEPROPERTY);
		String delimiter = getProperty(props, HW4Constants.DELIMITERPROPERTY);

		Set<Car> treeCar = new TreeSet<Car>();
		Set<Boat> treeBoat = new TreeSet<Boat>();
		Set<Bus> treeBus = new TreeSet<Bus>();

		System.out.println("\n---- Reading " + dataFile + " and populating the TreeSets (natural ordering) ----");
		readDataFile(dataFile, delimiter, treeCar, treeBoat, treeBus);

		System.out.println("\n---- Car TreeSet - ascending by engine size, then power source ----");
		printSet(treeCar);

		System.out.println("\n---- Boat TreeSet - ascending by length, then power source ----");
		printSet(treeBoat);

		System.out.println("\n---- Bus TreeSet - ascending by length, then power source ----");
		printSet(treeBus);

		Set<Car> treeCarEngineSize = new TreeSet<Car>(new CarEngineSize());
		Set<Boat> treeBoatLength = new TreeSet<Boat>(new BoatLength());
		Set<Bus> treeBusLength = new TreeSet<Bus>(new BusLength());

		System.out.println("\n---- Reading " + dataFile + " and populating the TreeSets (Comparator ordering) ----");
		readDataFile(dataFile, delimiter, treeCarEngineSize, treeBoatLength, treeBusLength);

		System.out.println("\n---- Car TreeSet with CarEngineSize - descending solely by engine size ----");
		printSet(treeCarEngineSize);

		System.out.println("\n---- Boat TreeSet with BoatLength - descending solely by length ----");
		printSet(treeBoatLength);

		System.out.println("\n---- Bus TreeSet with BusLength - descending solely by length ----");
		printSet(treeBusLength);

		System.out.println("\nAssignment 4 - In Class Part 2:");

		Queue<Boat> boatQueue = new PriorityQueue<Boat>(treeBoat);

		try {
			Boat knownBoat = new Boat(PowerTypes.GASOLINE, 100);
			Boat unknownBoat = new Boat(PowerTypes.DEISEL, 500);

			System.out.println("Boat in PriorityQueue: contains(" + knownBoat + ") returned: " + boatQueue.contains(knownBoat));
			System.out.println("Boat not in PriorityQueue: contains(" + unknownBoat + ") returned: " + boatQueue.contains(unknownBoat));
		}

		catch (BoatException be) {
			System.err.println(be.getMessage());
			be.printStackTrace();
		}

		while (!boatQueue.isEmpty()) {
			System.out.println("Polled: " + boatQueue.poll());
		}
	}

	private static Properties init(String[] args) {
		if (args.length != HW4Constants.REQUIREDARGS) {
			System.err.println("Please enter your properties file.");
			System.exit(HW4Constants.BADARGS);
		}

		Properties props = new Properties();

		try (FileInputStream fis = new FileInputStream(args[HW4Constants.PROPERTIESFILEARG])) {
			props.load(fis);
			props.list(System.out);
		}

		catch (IOException ioe) {
			System.err.println("Error loading properties file: " + ioe.getMessage());
			ioe.printStackTrace();
			System.exit(HW4Constants.BADPROPERTIESFILE);
		}

		String redirectFile = getProperty(props, HW4Constants.LOGFILEPROPERTY);
		String stage = props.getProperty(HW4Constants.STAGEPROPERTY);

		if (HW4Constants.DEVELOPMENTSTAGE.equals(stage)) {
			System.out.println("Stage is " + stage + " - STDOUT and STDERR are not redirected");
		}

		else {

			try {
				PrintStream redirectStream = new PrintStream(redirectFile);
				System.setOut(redirectStream);
				System.setErr(redirectStream);
			}

			catch (FileNotFoundException fe) {
				System.err.println("Cannot redirect stderr and stdout " + fe.getMessage());
				fe.printStackTrace();
				System.exit(HW4Constants.BADREDIRECT);
			}

			props.list(System.out);
		}

		return props;
	}

	private static String getProperty(Properties props, String propertyName) {
		String value = props.getProperty(propertyName);

		if (value == null || value.isEmpty()) {
			System.err.println("Missing required property: " + propertyName);
			System.exit(HW4Constants.MISSINGPROPERTY);
		}

		return value;
	}

	private static void verifyVehicles() {

		try {
			checkConsistent(new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.DEISEL, 60));
			checkConsistent(new Car(PowerTypes.FUELOIL, 9), new Car(PowerTypes.FUELOIL, 9), new Car(PowerTypes.ELECTRICITY, 9));
		}

		catch (CarException ce) {
			System.err.println(ce.getMessage());
			ce.printStackTrace();
		}

		try {
			checkConsistent(new Boat(PowerTypes.FUELOIL, 100), new Boat(PowerTypes.FUELOIL, 100), new Boat(PowerTypes.ELECTRICITY, 42));
			checkConsistent(new Boat(PowerTypes.GASOLINE, 300), new Boat(PowerTypes.GASOLINE, 300), new Boat(PowerTypes.DEISEL, 300));
		}

		catch (BoatException be) {
			System.err.println(be.getMessage());
			be.printStackTrace();
		}

		try {
			checkConsistent(new Bus(PowerTypes.DEISEL, 300), new Bus(PowerTypes.DEISEL, 300), new Bus(PowerTypes.GASOLINE, 500));
			checkConsistent(new Bus(PowerTypes.ELECTRICITY, 450), new Bus(PowerTypes.ELECTRICITY, 450), new Bus(PowerTypes.FUELOIL, 450));
		}

		catch (BusException be) {
			System.err.println(be.getMessage());
			be.printStackTrace();
		}
	}

	private static <T extends Comparable<T>> void checkConsistent(T first, T same, T different) {

		int sameCompare = first.compareTo(same);
		int differentCompare = first.compareTo(different);

		System.out.println("Equivalent:   " + first + " (hashCode " + first.hashCode() + ") and " + same + " (hashCode " + same.hashCode() + ")");
		System.out.println("  equals() returned: " + first.equals(same));
		System.out.println("  compareTo() returned: " + sameCompare);
		System.out.println("  same hashCode: " + (first.hashCode() == same.hashCode()));

		System.out.println("Inequivalent: " + first + " (hashCode " + first.hashCode() + ") and " + different + " (hashCode " + different.hashCode() + ")");
		System.out.println("  equals() returned: " + first.equals(different));
		System.out.println("  compareTo() returned: " + differentCompare);
		System.out.println("  same hashCode: " + (first.hashCode() == different.hashCode()));

		boolean sameAgree = first.equals(same) && sameCompare == HW4Constants.EQUALCOMPARE && first.hashCode() == same.hashCode();
		boolean differentAgree = !first.equals(different) && differentCompare != HW4Constants.EQUALCOMPARE && first.hashCode() != different.hashCode();

		if (sameAgree && differentAgree) {
			System.out.println("  " + first.getClass().getSimpleName() + " is consistent");
		}

		else {
			System.out.println("  " + first.getClass().getSimpleName() + " is NOT consistent");
		}
	}

	private static void readDataFile(String dataFile, String delimiter, Set<Car> cars, Set<Boat> boats, Set<Bus> buses) {

		try (Scanner sc = new Scanner(new File(dataFile))) {
			int lineNumber = 1;
			while (sc.hasNextLine()) {
				String line = sc.nextLine();

				if (!line.startsWith(HW4Constants.COMMENTPREFIX)) {
					addVehicle(line, delimiter, lineNumber, cars, boats, buses);
				}

				lineNumber++;
			}
		}

		catch (FileNotFoundException fe) {
			System.err.println("Your data file " + dataFile + " was not found");
			fe.printStackTrace();
			System.exit(HW4Constants.BADDATAFILE);
		}
	}

	private static void addVehicle(String line, String delimiter, int lineNumber, Set<Car> cars, Set<Boat> boats, Set<Bus> buses) {
		String[] fields = line.split(delimiter, HW4Constants.KEEPEMPTYFIELDS);

		if (fields.length != HW4Constants.VEHICLEFIELDS) {
			System.err.println("Line " + lineNumber + " - Invalid line, expected a vehicle type, a power source and a size");
			return;
		}

		String vehicle = fields[HW4Constants.TYPEFIELD];
		String powerType = fields[HW4Constants.POWERFIELD];

		switch (vehicle) {

			case HW4Constants.CARTYPE:

				try {
					int engineSize = Integer.parseInt(fields[HW4Constants.SIZEFIELD]);
					Car car = new Car(PowerTypes.valueOf(powerType), engineSize);
					System.out.println("Line " + lineNumber + " - add(" + car + ") returned: " + cars.add(car));
				}

				catch (IllegalArgumentException ie) {
					System.err.println("Line " + lineNumber + " - Invalid car information");
				}

				catch (CarException ce) {
					System.err.println("Line " + lineNumber + " - " + ce.getMessage());
					ce.printStackTrace();
				}

				break;

			case HW4Constants.BOATTYPE:

				try {
					int boatLength = Integer.parseInt(fields[HW4Constants.SIZEFIELD]);
					Boat boat = new Boat(PowerTypes.valueOf(powerType), boatLength);
					System.out.println("Line " + lineNumber + " - add(" + boat + ") returned: " + boats.add(boat));
				}

				catch (IllegalArgumentException ie) {
					System.err.println("Line " + lineNumber + " - Invalid boat information");
				}

				catch (BoatException be) {
					System.err.println("Line " + lineNumber + " - " + be.getMessage());
					be.printStackTrace();
				}

				break;

			case HW4Constants.BUSTYPE:

				try {
					int busLength = Integer.parseInt(fields[HW4Constants.SIZEFIELD]);
					Bus bus = new Bus(PowerTypes.valueOf(powerType), busLength);
					System.out.println("Line " + lineNumber + " - add(" + bus + ") returned: " + buses.add(bus));
				}

				catch (IllegalArgumentException ie) {
					System.err.println("Line " + lineNumber + " - Invalid bus information");
				}

				catch (BusException be) {
					System.err.println("Line " + lineNumber + " - " + be.getMessage());
					be.printStackTrace();
				}

				break;

			default:
				System.err.println("Line " + lineNumber + " - Invalid vehicle type");
		}
	}

	private static void printSet(Set<? extends Vehicle> vehicles) {
		System.out.println("Number of elements: " + vehicles.size());

		for (Vehicle vehicle : vehicles) {
			System.out.println(vehicle);
		}
	}
}

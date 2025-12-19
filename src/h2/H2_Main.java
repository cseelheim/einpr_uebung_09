package h2;

import java.util.ArrayList;

public class H2_main {

	public static void main(String[] args) {
		Passenger a = new Passenger("Anna", 2, true);
		Passenger b = new Passenger("Ben", 1, true);
		Passenger c = new Passenger("Clara", 2, true);
		Passenger d = new Passenger("David", 0, true);
		Passenger e = new Passenger("Emilia", 10, false);
		Passenger f = new Passenger("Fiona", 8, true);
		Passenger h = new Passenger("Henry", 1, false);

		Bus bus = new Bus();
		bus.enterBus(a);
		bus.enterBus(b);
		bus.enterBus(c);
		bus.enterBus(d);
		bus.enterBus(e);
		System.out.println("Start Haltestelle:");
		printBusPassenger(bus);

		System.out.println();
		System.out.println();

		System.out.println("1. Haltestelle:");
		bus.nextStop();
		printBusPassenger(bus);

		System.out.println();
		System.out.println();

		System.out.println("2. Haltestelle:");
		Passenger[] boarding = { f };
		bus.nextStop(boarding);
		printBusPassenger(bus);

		System.out.println();
		System.out.println();

		System.out.println("Passagiere mit Schwarzfahrer:");
		printBusPassenger(bus);
		bus.enterBus(h);
		ArrayList<Passenger> passengersWithoutTickets = bus.findPassengersWithoutTickets();
		for (Passenger p : passengersWithoutTickets) {
			System.out.println(p);
		}
		System.out.println("Passagiere ohne Schwarzfahrer:");
		printBusPassenger(bus);

		System.out.println();
		System.out.println();

		System.out.println("Umstieg in einen anderen Bus:");
		Bus busA = new Bus();
		busA.enterBus(a);
		busA.enterBus(b);
		busA.enterBus(c);
		System.out.print("Bus A: ");
		printBusPassenger(busA);

		Bus busB = new Bus();
		System.out.print("Bus B: ");
		printBusPassenger(busB);

		String[] names = { "Anna", "Clara" };
		busA.transferPassengers(busB, names);

		System.out.print("Bus A: ");
		printBusPassenger(busA);
		System.out.print("Bus B: ");
		printBusPassenger(busB);
	}

	public static void printBusPassenger(Bus bus) {
		String busPassengerAsString = "[";

		for (Passenger p : bus.passengers) {
			busPassengerAsString += p + ", ";
		}

		busPassengerAsString += "]";

		System.out.println(busPassengerAsString);
	}
}

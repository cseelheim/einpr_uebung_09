package h2;

import java.util.ArrayList;

public class Bus {
	public ArrayList<Passenger> passengers;

	public Bus() {
		this.passengers = new ArrayList<Passenger>();
	}

	public void enterBus(Passenger p) {
		passengers.add(p);
	}

	private void exitBus() {
		ArrayList<Passenger> passengersToExit = new ArrayList<Passenger>();

		for (Passenger p : passengers) {
			if (p.planned == p.visited)
				passengersToExit.add(p);
		}

		passengers.removeAll(passengersToExit);
	}

	public void nextStop(Passenger[] boarding) {
		for (Passenger p : passengers) {
			p.visited += 1;
		}
		exitBus();

		for (Passenger p : boarding) {
			enterBus(p);
		}
	}

	public void nextStop() {
		Passenger[] boarding = new Passenger[0];
		nextStop(boarding);
	}

	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> passengersWithoutTickets = new ArrayList<Passenger>();

		for (Passenger p : passengers) {
			if (p.ticket == false) {
				passengersWithoutTickets.add(p);
			}
		}
		passengers.removeAll(passengersWithoutTickets);

		return passengersWithoutTickets;
	}

	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		ArrayList<Passenger> passengersToTransfer = new ArrayList<Passenger>();

		for (String passengerName : passengerNames) {
			for (Passenger p : passengers) {
				if (passengerName == p.name) {
					passengersToTransfer.add(p);
					otherBus.enterBus(p);
				}
			}
		}

		passengers.removeAll(passengersToTransfer);
	}
}

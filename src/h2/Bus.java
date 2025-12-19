package h2;

import java.util.ArrayList;

public class Bus {
	private ArrayList<Passenger> passengers;

	public Bus() {
		this.passengers = new ArrayList<Passenger>();
	}

	public void enterBus(Passenger p) {
		passengers.add(p);
	}

	private void exitBus() {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			if (p.planned == p.visisted)
				passengers.remove(i);
		}
	}

	public void nextStop(Passenger[] boarding) {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).visisted += 1;
		}
		exitBus();

		for (int i = 0; i < boarding.length; i++) {
			enterBus(boarding[i]);
		}
	}

	public void nextStop() {
		Passenger[] boarding = new Passenger[0];
		nextStop(boarding);
	}

	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> passengersWithoutTickets = new ArrayList<Passenger>();

		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			if (p.ticket == false) {
				passengersWithoutTickets.add(p);
				passengers.remove(i);
			}
		}

		return passengersWithoutTickets;
	}

	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);

			for (int j = 0; j < passengerNames.length; j++) {
				if (passengerNames[j] == p.name) {
					passengers.remove(i);
					otherBus.enterBus(p);
				}
			}

		}
	}
}

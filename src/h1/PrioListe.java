package h1;

import java.util.ArrayList;

public class PrioListe {
	public ArrayList<Patient> myList = new ArrayList<Patient>();

	public void addPatient(Patient p) {
		if (myList.isEmpty()) {
			myList.add(p);
		} else {

			for (int i = 0; i < myList.size(); i++) {
				Patient currentPatient = myList.get(i);

				if (p.prio < currentPatient.prio) {
					myList.add(i, p);
					return;
				} else if (i + 1 == myList.size()) {
					myList.add(p);
					return;
				}
			}
		}
	}

	public Patient getNextPatient() {
		Patient p = myList.getFirst();
		myList.remove(0);
		return p;

	}

	public int getPosition(Patient p) {
		return myList.indexOf(p);
	}
}

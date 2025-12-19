package h1;

public class H1_main {

	public static void main(String[] args) {
		Patient a = new Patient("A", 1);
		Patient b = new Patient("B", 10);
		Patient c = new Patient("C", 5);
		Patient d = new Patient("D", 7);
		Patient e = new Patient("E", 99);

		PrioListe pList = new PrioListe();
		pList.addPatient(a);
		pList.addPatient(b);
		pList.addPatient(c);
		printPrioListe(pList);

		pList.addPatient(d);
		printPrioListe(pList);

		System.out.println("Soll: A - Ist: " + pList.getNextPatient().name);
		printPrioListe(pList);

		System.out.println("Soll: 1 - Ist: " + pList.getPosition(d));
		System.out.println("Soll: -1 - Ist: " + pList.getPosition(e));

		Patient f = new Patient("F", 2);
		pList.addPatient(f);
		pList.addPatient(a);
		printPrioListe(pList);
		System.out.println("Soll: 2 - Ist: " + pList.getPosition(c));
	}

	public static void printPrioListe(PrioListe pList) {
		String prioListeAsString = "[";

		for (Patient p : pList.myList) {
			prioListeAsString += " <" + p.name + "," + p.prio + ">, ";
		}

		prioListeAsString += "]";

		System.out.println(prioListeAsString);
	}

}

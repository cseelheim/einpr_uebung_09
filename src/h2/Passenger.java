package h2;

public class Passenger {
	public String name;
	public int planned, visisted;
	public boolean ticket;

	public Passenger(String name, int planned, boolean ticket) {
		this.name = name;
		this.planned = planned;
		this.ticket = ticket;
		visisted = 0;
	}
}

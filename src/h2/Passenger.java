package h2;

public class Passenger {
	public String name;
	public int planned, visited;
	public boolean ticket;

	public Passenger(String name, int planned, boolean ticket) {
		this.name = name;
		this.planned = planned;
		this.ticket = ticket;
		visited = 0;
	}

	public String toString() {
		return "< Name: " + name + ", Planned: " + planned + ", Ticket: " + ticket + ", Visisted: " + visited + " >";
	}
}

package defaults;

public class Movie {
	
	int ticket;			// class variable
	static int total_ticket;
	Movie(int n)		// Default Constructor
	{
		ticket = n;
		total_ticket += n;
	}
	void ticketinfo()
	{
		System.out.println("No Of Tickets Booked-" + ticket);
	}
	static void totalTicket()
	{
		System.out.println("Total Number of tickets booked - " + total_ticket);
	}
	public static void main(String[] args) {
	
		Movie gopi = new Movie(5); // Object created by using new keyword
		Movie shiva = new Movie(8); // Another Object created by using new keyword
		Movie kirthi = new Movie(12);
		gopi.ticketinfo();
		shiva.ticketinfo();
		kirthi.ticketinfo();
		// Without creating a object --- To Access static method
		totalTicket(); // Using Only Method name
	}

}

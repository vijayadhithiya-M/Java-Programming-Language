package Examples;
public interface AdministrationOffice {
	
	void studentEnrollment(); // Abstract Method

}


public interface Department {
	
	void EEE();
	void ECE();
	void CSE();
	void IT();
	void MECH();

}

public interface Library {
	
	void Authorized_Students();
	void Non_Authorized_Students();

}


public class College implements Department,Library,AdministrationOffice
{
	String collegeName;
	int no_Of_Students;
	int no_of_Authorized_Students;
	int no_of_Non_Authorized_Students;
	College(String collegeName,int no_Of_Students,int nAS,int nNAS)	// Constructor
	{
		this.collegeName = collegeName;
		this.no_Of_Students = no_Of_Students;
		no_of_Authorized_Students = nAS;
		no_of_Non_Authorized_Students = nNAS;
	}
	public void Authorized_Students()
	{
		System.out.println("Total Number of Authorized Students - " + no_of_Authorized_Students);
	}
	public void Non_Authorized_Students()
	{
		System.out.println("Total Number of Non Authorized Students - " + no_of_Non_Authorized_Students );
	}
	public void studentEnrollment()
	{
		System.out.println("Total Number of Students - " + no_Of_Students);
	}
	public void MECH()
	{
		System.out.println("Mechical Engineering");
	}
	public void EEE()
	{
		System.out.println("Electrial & Electronic Engineering");
	}
	public void ECE()
	{
		System.out.println("Electronic Engineering");
	}
	public void CSE()
	{
		System.out.println("Computer Science & Engineering");
	}
	public void IT()
	{
		System.out.println("Information Technology");
	}

	public static void main(String[] args) {
		
		College C = new College("St.Peter Engg",2500,2000,500);
		System.out.println("College Name - " + C.collegeName);
		C.studentEnrollment();
		C.Authorized_Students();
		C.Non_Authorized_Students();
		C.CSE();
		C.ECE();
		C.MECH();
		C.EEE();
		C.IT();
	}

}





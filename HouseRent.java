import java.util.Scanner;
public class HouseRent extends Notice
{
	public static Scanner input=new Scanner(System.in);
	
	private String houseName;
	private String houseNo;
	private String floor;
	private String details;
	private double rent;
	
	HouseRent(){}
	HouseRent(String houseName, String houseNo, String floor, String details, double rent)
	{
		this.houseName = houseName;
		this.houseNo = houseNo;
		this.floor = floor;
		this.details = details;
		this.rent = rent;
	}
	public void setHouseName(String houseName)
	{
		this.houseName = houseName;
	}
	public void setHouseNo(String houseNo)
	{
		this.houseNo = houseNo;
	}
	public void setFloor(String floor)
	{
		this.floor = floor;
	}
	public void setDetails(String details)
	{
		this.details = details;
	}
	public void setRent(double rent)
	{
		this.rent = rent;
	}
	public String getHouseName()
	{
		return houseName;
	}
	public String getHouseNo()
	{
		return houseNo;
	}
	public String getFloor()
	{
		return floor;
	}
	public String getDetails()
	{
		return details;
	}
	public double getRent()
	{
		return rent;
	}
	final public void addBill(double a, double b)
	{
		System.out.println("Electricity bill is: "+a);
		System.out.println("Wasa bill is: "+b);
	}
	final public void addBill(double c)
	{
		System.out.println("Gas bill is: "+c);
	}
	public void showDetails()
	{
		System.out.println("House Name is: "+houseName);
		System.out.println("House Number is: "+houseNo);
		System.out.println("Floor Number is: "+floor);
		System.out.println("Room Details is : "+details);
		System.out.println("Monthly Rent is: "+rent);
	}
	public void shownotice()
	{
		System.out.println("TO-LET For Bachelor");
	}
	
	public void order()
	{
	int press;
	System.out.println("Do You Want To Take The Room");
	System.out.println("1.Yes");
	System.out.println("2.No");
	
	press = input.nextInt();
	
	switch(press)
	{
		case 1:
		System.out.println("***+++*** Welcome Maa Vila ***+++***");
		System.out.println();
		break;
		
		case 2:
		System.out.println("You May Go Now");
		System.out.println();
		break;
	}
	}
	
		
}
		
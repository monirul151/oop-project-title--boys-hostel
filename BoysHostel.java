import java.util.Scanner;
public class BoysHostel extends HouseRent
{
	private String hostelName;
	private String address;
	private String name;
	
	BoysHostel(){}
	BoysHostel(String hostelName, String address)
	{
		this.hostelName = hostelName;
		this.address = address;
	}
	public void setHostelName(String hostelName)
	{
		this.hostelName = hostelName;
	}
	public void setAddress(String address)
	{
		this.address = address;
	}
	public String getHostelName()
	{
		return hostelName;
	}
	public String getAddress()
	{
		return address;
	}
	public void showDetails()
	{
		System.out.println("Hostel Name is: "+hostelName);
		System.out.println("Hostel Address is: "+address);
	}
	public void packageRoom()
	{
		System.out.println("--+--Package of Room--+--");
		System.out.println(" NO.   PACKAGES                                         RENT ");
        System.out.println(" 1.    2 Bedroom + 1 Drawing + 1 Kitchen + 2 Washroom   15000 ");
        System.out.println(" 2.    1 Bedroom + 1 Drawing + 1 Kitchen + 1 Washroom   13000 ");
        System.out.println(" 3.    2 Bedroom + 1 Drawing + 1 Washroom               11000 ");
        System.out.println(" 4.    1 Bedroom + 1 Drawing + 1 Washroom               10000 ");
        System.out.println(" 5.    2 Bedroom + 1 Kitchen + 1 Washroom                9000 ");
		System.out.println(" 6.    1 Bedroom + 1 Kitchen + 1 Washroom                8000 ");
		System.out.println(" 7.    2 Bedroom + 1 Washroom                            7000 ");
		System.out.println(" 8.    1 Bedroom + 1 Washroom                            6000 ");
		System.out.println();
	}
	
	public void confirm()
	{
	int digit;
	System.out.println("Enter any package number that you choose: ");
	digit = input.nextInt();
	
	switch(digit)
	{
		case 1:
		System.out.println("You select package 1");
		break;
		
		case 2:
		System.out.println("You select package 2");
		break;
		
		case 3:
		System.out.println("You select package 3");
		break;
		
		case 4:
		System.out.println("You select package 4");
		break;
		
		case 5:
		System.out.println("You select package 5");
		break;
		
		case 6:
		System.out.println("You select package 6");
		break;
		
		case 7:
		System.out.println("You select package 7");
		break;
		
		case 8:
		System.out.println("You select package 8");
		break;
		
		default:
		System.out.println("No package select yet");
	}
	}
	
}
	
	
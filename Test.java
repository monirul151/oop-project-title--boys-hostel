import java.util.Scanner;
public class Test
{
	public static void main(String args[])
	{
		Notice n1;
		n1 =new HouseRent();
		n1.shownotice();
		
		
		System.out.println("****** House Rent Information is ******");
		HouseRent hr =new HouseRent("Maa Vila","7/37","4th floor","2 Bedroom + 1 Dining + 1 Kitchen + 2 Washroom",20000);
		hr.showDetails();
		hr.addBill(1200,500);
		hr.addBill(1000);
		hr.order();
		
		
		System.out.println("****** Boys Hostel Information is ******");
		BoysHostel bh =new BoysHostel("ADOMJI BOYS HOSTEL","10A,Sarkular Road New Eskaton Dhaka");
		bh.showDetails();
		bh.packageRoom();
		bh.confirm();
		
		HostelDetails hd =new HostelDetails();
		
		Scanner input=new Scanner(System.in);
		String name;
		String address;
		int age;
		int phone;
		
		System.out.print("Enter Your Name : ");
		name = input.nextLine();
		hd.setName(name);
		
		System.out.print("Enter Your Addrss : ");
		address = input.nextLine();
		
		System.out.print("Enter Your Age : ");
		age = input.nextInt();
		
		System.out.print("Enter Your Phone Number : ");
		phone = input.nextInt();
		
		System.out.println(hd.getName());
		
		
	}
}
		
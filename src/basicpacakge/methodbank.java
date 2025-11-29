package basicpacakge;

public class methodbank {

	public static void main(String[] args) {
		methodbank obj = new methodbank();
		obj.display();
		double balance =(45000);
		System.out.print("Account Balance");
		System.out.println(balance);
		double total=balance+obj.deposit(800000);
		System.out.println("Total balance after deposit "+total);
		double totalad=total-obj.withdraw(17777.90);
		System.out.println("Total balance after withdrawal "+totalad);
	}
		public double withdraw(double d) {
		// TODO Auto-generated method stub
		return 0;
	}
		public void display() {
		String bankname="SBI";
		System.out.print("BankName");
		System.out.println(bankname);
		String branch="Thalayolaparmbu";
		System.out.print("Branch");
		System.out.println(branch);
		String accname="Ann";
		System.out.print("Account holder Name ");
		System.out.println(accname);
		int accno=1382356;
		System.out.print("Account Number ");
		System.out.println(accno);
		}
		public double deposit(double dept)
		{
		System.out.println("deposited amount "+dept);
		return dept;
		}
		
		}

	



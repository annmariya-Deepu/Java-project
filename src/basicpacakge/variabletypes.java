package basicpacakge;

public class variabletypes {
	
	int stID;// Instance Variable
	static String companyname="Luminar";// Static variable

	public static void main(String[] args) {
		
		variabletypes student1=new variabletypes();
		System.out.println(student1.stID=100);
		student1.markdetails();
		
		variabletypes student2=new variabletypes();
		System.out.println(student2.stID=101);
		
		System.out.println(variabletypes.companyname);
		
		
	}
     
	public void markdetails()
	{
		int mark=100;//local variable
		System.out.println("Mark=+mark");
	}
}

package basicpacakge;

public class nestedif {

	public static void main(String[] args) {
		int age=21,weight=51;
		if (age>18)
		{
			if(weight>50)
			{
				System.out.println("eligible");
			}
			else
			{
				System.out.println("ineligible");
			}
		}
		else
		{
			System.out.println("not eligible");
		}
	}
}
		

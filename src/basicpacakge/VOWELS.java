package basicpacakge;
import java.util.Scanner;
public class VOWELS {

	public static void main(String[] args) {
		
		        Scanner sc=new Scanner(System.in);
		        System.out.println("enter a string:");
		        String st=sc.nextLine();
		            char[] c = st.toCharArray();
                    int vowel=0;

		           
		           for (char temp:c) {
		                if (temp== 'a' || temp == 'e' || temp == 'i' || temp == 'o' || temp== 'u') {
		                    vowel++;
		                }
		        
		        System.out.println("The total number of vowels : " +vowel);
		    }
		}
}



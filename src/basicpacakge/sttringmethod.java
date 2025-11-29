package basicpacakge;

public class sttringmethod {

	public static void main(String[] args) {
		String s="ann mariya";
				String s1="ann";
				String s2="mariya";
				
				//equals
				System.out.println(s.equals(s1));
				System.out.println(s1.equals(s2));
				System.out.println(s1.equalsIgnoreCase(s2));
				
				
				//concatination
				System.out.println(s1.concat(s2));
				System.out.println(3+2+s1+5+3);
				
				//contains
				System.out.println(s.contains("asdfghjkl"));
				
				//startswith and endswith
				System.out.println(s.startsWith("ann"));
				System.out.println(s.endsWith("mariya"));
				
				
				//touppercase & to lowercase
				System.out.println(s.toUpperCase());
				System.out.println(s.toLowerCase());
				
				//charat
				System.out.println(s1.charAt(1));
				
				//trim
				String s3="ann";
				System.out.println(s3.trim());
				
				//length
				System.out.println(s3.length());
				
				//replace
				System.out.println(s.replace("ann", "anza"));
				
				//toCharArray
				String s4="hello ann";
						char[] c=s4.toCharArray();
				for (char v:c)
				{
					System.out.println(v);
				}
				
               
				//split
				String st="new string methods";
				String[] starray=st.split(" ");
				for(String tmp:starray)
				{
					System.out.println(tmp);
				
				}
				
				
				

	}

}

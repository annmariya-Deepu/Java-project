package basicpacakge;

public class operators {

	public static void main(String[] args) {
		System.out.println("---arithmetic operators---");
		int a=10,b=20;
		System.out.println("a+b = "+(a+b));
		System.out.println("a+b = "+(a-b));
		System.out.println("a+b = "+(a*b));//Quotient 2
		System.out.println("a+b = "+(a%b));//Reminder 0
		
		
		System.out.println("---assignment operators---");
		int c=a;
		System.out.println("c=a" +c);
		System.out.println("a+=b  "+(a+=b));//a=a+b  a=20+10=30
		System.out.println("a-=b  "+(a-=b));//a=a-b a=30-10=20
		
		
		System.out.println("---relational operators---");
		int d1=20,d2=40;
		System.out.println("d1==d2" +(d1==d2));
		System.out.println("d1>d2 "+(d1>d2));
		System.out.println("d1<d2  "+(d1<d2));
		System.out.println("d1<=d2  "+(d1<=d2));
		System.out.println("d1!=d2  "+(d1!=d2));
		
		
		System.out.println("---logical operators---");
        String un="abc";
        String lo="abc123";
        
        System.out.println((un=="abc")&&(lo=="abc123"));
        System.out.println((un=="abcd")&&(lo=="abc123"));
        System.out.println((un=="abc")&&(lo=="abc1234"));
        System.out.println(!(un=="abc"));
        
        System.out.println("---unary operators---");
        // ++ --->increment by 1
        // -- ---> decrement by 1
        int u=10;
        System.out.println(u++); //u=10 post increment
        System.out.println(u); //u=11
        System.out.println(++u); //u=12 pre increment
        System.out.println(u--); //u=12 post increment
        System.out.println(u); //u=11
        System.out.println(--u); //u=10
        

	}

}

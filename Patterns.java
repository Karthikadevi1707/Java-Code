import java.util.regex.*;
public class Patterns {

	public static void main(String[] args) {
//		Pattern p=Pattern.compile("[0-9]+");
//		Matcher m=p.matcher("text123");
//		while(m.find()) {
//			System.out.println(m.group());
//		}
//		Pattern p1=Pattern.compile("[0-9]+");
//		Matcher m1=p1.matcher("text123test3123");
//		while(m1.find()) {
//			System.out.println(m1.group());
//		}
		
//		Pattern a=Pattern.compile("[a-zA-Z]+");
//		Matcher m2=a.matcher("text123test13123ABC");
//		while(m2.find()) {
//			System.out.println(m2.group());
//		}
		
//		Pattern a=Pattern.compile("[a-zA-Z0-9]+");
//		Matcher m2=a.matcher("text123test13123ABC");
//		while(m2.find()) {
//			System.out.println(m2.group());
//		}
		
		//phone number
		
//		String t="9087654321";
//		boolean b=(t.matches("^[6-9]\\d{9}$"));
//		System.out.println(b);
		
		//Email Validation
		
//		String str="karthika17@gmail.com";
//		boolean b=(str.matches("^[a-zA-Z0-9.+_-]+@[a-z]+\\.[a-z]{2,}$"));
//		System.out.println(b);
		
		// Password Validation
		
		String str="Karthika@@170226";
		boolean b=(str.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%]).{8,}$"));
		System.out.println(b);
		
	}

}
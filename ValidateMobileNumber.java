import java.util.Scanner;
public class ValidateMobileNumber {
    	public static void main(String[] args) {
            
            //Mobile Number Validation

    		String t="9087654321";
    		boolean b=(t.matches("^[6-9]\\d{9}$"));
    		System.out.println(b);
        }

}

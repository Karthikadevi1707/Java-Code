import java.util.Scanner;
public class ValidateEmail {
    public static void main(String[] args){
    	//Email Validation
		
		String str="karthika17@gmail.com";
		boolean b=(str.matches("^[a-zA-Z0-9.+_-]+@[a-z]+\\.[a-z]{2,}$"));
		System.out.println(b);
    }
}

import java.util.*;
public class armstrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		int original=n,temp=n;
		int count=0;
		int total=0;
		
		while(n>0) {
			n=n/10;
			count++;
		}
		
		while(temp>0) {
			int rem=temp%10;
			total+=(int)Math.pow(rem,count);
		    temp=temp/10;
		}
		if(original==total) {
			System.out.println("The Given Number is "+original+" Armstrong");
		}
		else {
			System.out.println("Not an Armstrong Number");
		}
		sc.close();

	}

} 
    


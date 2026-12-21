import java.util.*;
public class fibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int n=sc.nextInt();
		System.out.println("");
        
        int i=1;
        int f0=0,f1=1;
        while (i<=n){
            System.out.print(f0+" ");
            int temp=f1+f0;
            f1=f0;
            f0=temp;
            i=i+1;
        }
        
		sc.close();

	}
}

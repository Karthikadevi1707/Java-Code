import java.util.Scanner;

public class StringCountNumberOfDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char[] ch=str.toCharArray();
		int count=0;
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='0' && ch[i]<='9') {
				count++;
			}
			else {
				continue;
			}
		}
		System.out.println("Digit Count is: "+count);
        sc.close();
	}

}

import java.util.Scanner;

public class StringContainsOnlyAlphabets {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		
//		char[] ch=str.toCharArray();
//		boolean temp=true;
//		for(int i=0;i<ch.length;i++) {
//			if(ch[i]>='a' && ch[i]<='z' || ch[i]>='A' && ch[i]<='Z') {
//				continue;
//			}
//			temp=false;
//			break;
//		}
//		if(temp) {
//			System.out.println("The given string contains only alphabets");
//		}
//		else {
//			System.out.println("The given string contains not only alphabets");
//		}
		
		if(str.matches("[a-zA-Z]+")) {
			System.out.println("The given string contains only alphabets");
		}
		else {
			System.out.println("The given string not contains only alphabets");
		}
		sc.close();

	}

}
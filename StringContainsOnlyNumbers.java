import java.util.Scanner;
public class StringContainsOnlyNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
//		boolean temp=true;
//		char[] ch=str.toCharArray();
//		for(int i=0;i<ch.length;i++) {
//			if(ch[i]>='0' && ch[i]<='9') {
//				continue;
//			}
//			else {
//				temp=false;
//				break;
//			}
//		}
//		if(temp) {
//			System.out.println("This string contains only Numbers");
//		}
//		else {
//			System.out.println("This string not contains only Numbers");
//		}

		if (str.matches("[0-9]+")) {
		    System.out.println("Contains only Numbers");
		} else {
		    System.out.println("Does not contain only Numbers");
		}
		
		sc.close();

	}

}

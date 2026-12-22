
import java.util.Scanner;

public class StringCountSpecialCharacters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char[] ch=str.toCharArray();
		int count=0;
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='0' && ch[i]<='9' || ch[i]>='a' && ch[i]<='z' || ch[i]>='A' && ch[i]<='Z' || ch[i]==' ') {
				continue;
			}
			else {
				count++;
			}
		}
		System.out.println("Special Character Count is: "+count);
        sc.close();

	}

}

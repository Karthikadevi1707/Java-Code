import java.util.Scanner;
public class TwoDArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a no of Rows:");
		int rows=sc.nextInt();
		System.out.print("Enter a no of Columns:");
		int cols=sc.nextInt();
		int[][] matrix=new int[rows][cols];
		int[][] transpose=new int[rows][cols];
		
		System.out.println("Enter a Matrix Value:");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		
//		for(int i=0;i<rows;i++) {
//			for(int j=0;j<cols;j++) {
//				transpose[j][i]=matrix[i][j];
//			}
//		}
//		for(int i=0;i<rows;i++) {
//			for(int j=0;j<cols;j++) {
//				System.out.print(transpose[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		for(int j=0;j<cols;j++) {
			for(int i=0;i<rows;i++) {
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();

	}

}

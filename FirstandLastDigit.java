import java.util.*;
import java.lang.*;
import java.io.*;

class FirstandLastDigit {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();

            int last = N % 10;

            while (N >= 10) {
                N = N / 10;
            }

            int first = N;

            int sum = first + last;

            System.out.println(sum);
        }

        sc.close();
    }
}

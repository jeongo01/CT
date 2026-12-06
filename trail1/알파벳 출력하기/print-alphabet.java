import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        char ch = 'A';

        for(int i = 1; i <= N; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(ch);
                       
                if(ch == 'Z') {
                    ch = 'A';
                } else {
                    ch++;
                }

            }
            System.out.println();
        }
        
    }
}
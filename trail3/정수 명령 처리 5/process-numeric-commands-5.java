import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> results = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            String cmd = sc.next();

            if(cmd.equals("push_back")) {
                results.add(sc.nextInt());
            } else if(cmd.equals("pop_back")) {
                results.remove(results.size() - 1);
            } else if(cmd.equals("size")) {
                System.out.println(results.size());
            } else if(cmd.equals("get")){
                System.out.println(results.get(sc.nextInt() - 1));
            }
        }

    }
}
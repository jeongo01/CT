import java.util.LinkedList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> l = new LinkedList<>(); 
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String command = sc.next();
            if(command.startsWith("push")) {
                if(command.equals("push_front")) {
                    l.addFirst(sc.nextInt());
                } else {
                    l.addLast(sc.nextInt());
                }
                
            } else if(command.startsWith("pop")) {
                if(command.equals("pop_front")) {
                    System.out.println(l.pollFirst());
                } else {
                    System.out.println(l.pollLast());
                }
                
            } else if(command.equals("size")) {
                System.out.println(l.size());

            } else if(command.equals("empty")) {
                if(l.isEmpty()) {
                    System.out.println("1");
                } else {
                    System.out.println("0");
                }

            } else if(command.equals("front")) {
                System.out.println(l.peekFirst());
            } else if(command.equals("back")) {
                System.out.println(l.peekLast());
            }

        }
    }
}
import java.util.Scanner;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        String s = sc.next();

        // 1. 식빵들을 리스트에 넣기
        LinkedList<Character> l = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            l.add(s.charAt(i));
        }

        // 2. 커서를 맨 뒤에서 시작
        ListIterator<Character> it = l.listIterator(l.size());

        // 3. 명령어 처리
        for (int i = 0; i < m; i++) {
            String cmd = sc.next();

            if (cmd.equals("L")) {
                if (it.hasPrevious()) it.previous();   // 앞으로 한 칸
            } else if (cmd.equals("R")) {
                if (it.hasNext()) it.next();           // 뒤로 한 칸
            } else if (cmd.equals("D")) {
                if (it.hasNext()) {
                    it.next();     // 뒤의 빵을 "받고"
                    it.remove();   // 방금 받은 빵을 지움
                }
            } else if (cmd.equals("P")) {
                char c = sc.next().charAt(0);  // "P s"에서 s
                it.add(c);                     // 커서 위치에 넣고, 커서는 그 뒤로
            }
        }

        // 4. 한 줄로 출력
        StringBuilder sb = new StringBuilder();
        for (char c : l) sb.append(c);
        System.out.println(sb);
    }
}
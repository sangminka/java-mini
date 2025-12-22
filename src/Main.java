import model.Member;
import service.MemberService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MemberService service = new MemberService();

        while (true) {
            System.out.println("1.회원등록 2.목록조회 3.회원조회 4.수정 5.삭제 6.종료");
            System.out.print("선택: ");
            int menu = sc.nextInt();
            sc.nextLine(); // 버퍼 비우기

            switch (menu) {
                case 1: //등록
                    System.out.print("id: ");
                    String id = sc.nextLine().trim();
                    if (id.isEmpty()) {
                        System.out.println("id는 비어있을 수 없습니다.");
                        continue;
                    }

                    System.out.print("pw: ");
                    String pw = sc.nextLine().trim();
                    if (pw.isEmpty()) {
                        System.out.println("pw는 비어있을 수 없습니다.");
                        continue;
                    }
                    System.out.print("name: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("name은 비어있을 수 없습니다.");
                        continue;
                    }
                    System.out.print("age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    boolean ok = service.add(new Member(id, pw, name, age));
                    System.out.println(ok ? "등록 완료" : "id 중복! 등록 실패");

                    break;
                case 2://목록
                    service.list();
                    break;
                case 3:
                    System.out.print("조회할 ID: ");
                    id = sc.nextLine().trim();
                    if (id.isEmpty()) {
                        System.out.println("id는 비어있을 수 없습니다.");
                        continue;
                    }

                    Member m = service.findById(id);
                    System.out.println(m != null ? m : "해당 id 회원이 없습니다.");
                    break;
                case 4:
                    System.out.print("수정할 ID: ");
                    id = sc.nextLine().trim();
                    if (id.isEmpty()) {
                        System.out.println("id는 비어있을 수 없습니다.");
                        continue;
                    }

                    System.out.print("새 PW");
                    pw = sc.nextLine().trim();
                    if (pw.isEmpty()) {
                        System.out.println("pw는 비어있을 수 없습니다.");
                        continue;
                    }

                    System.out.print("새 name");
                    name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("name은 비어있을 수 없습니다.");
                        continue;
                    }

                    System.out.print("새 age");
                    age = sc.nextInt();
                    sc.nextLine();

                    ok = service.update(id, pw, name, age);
                    System.out.println(ok ? "수정 완료" : "해당 id 회원이 없습니다.");
                    break;
                case 5:
                    System.out.print("삭제할 id: ");
                    id = sc.nextLine().trim();
                    if (id.isEmpty()) {
                        System.out.println("id는 비어있을 수 없습니다.");
                        continue;
                    }

                    ok = service.delete(id);
                    System.out.println(ok ? "삭제 완료" : "삭제할 id 회원이 없습니다.");
                    break;
                case 6:
                    System.out.println("종료");
                    return;
                default:
                    System.out.println("잘못된 선택");
            }


        }

    }
}

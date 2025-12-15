import model.Member;
import service.MemberService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MemberService service = new MemberService();
        
        while (true){
            System.out.println("1.회원등록 2.목록조회 3.회원조회 4.수정 5.삭제 6.종료");
            System.out.print("선택: ");
            int menu = sc.nextInt();
            sc.nextLine(); // 버퍼 비우기

            if (menu == 1){
                System.out.print("id: ");
                String id = sc.nextLine();

                System.out.print("pw: ");
                String pw = sc.nextLine();

                System.out.print("name: ");
                String name = sc.nextLine();

                System.out.print("age: ");
                int age = sc.nextInt();
                sc.nextLine();

                boolean ok = service.add(new Member(id, pw, name, age));
                System.out.println(ok ? "등록 완료" : "id 중복! 등록 실패");
            } else if (menu == 2) {
                service.list();
            } else if (menu == 3) {
                System.out.print("조회할 ID: ");
                String id = sc.nextLine();

                Member m =service.findById(id);
                System.out.println(m != null ? m : "해당 id 회원이 없습니다.");
            } else if (menu == 4) {
                System.out.print("수정할 ID: ");
                String id = sc.nextLine();

                System.out.println("새 PW");
                String pw = sc.nextLine();

                System.out.println("새 name");
                String name = sc.nextLine();

                System.out.println("새 age");
                int age = sc.nextInt();
                sc.nextLine();

                boolean ok = service.update(id,pw,name,age);
                System.out.println(ok ? "수정 완료" : "해당 id 회원이 없습니다.");
            } else if (menu == 5) {
                System.out.print("삭제할 id: ");
                String id = sc.nextLine();

                boolean ok = service.delete(id);
                System.out.println(ok ? "삭제 완료" : "삭제할 id 회원이 없습니다.");
            } else if (menu == 6) {
                System.out.println("종료");
                break;
            } else {
                System.out.println("잘못된 선택");
            }
        }

        sc.close();
    }
}

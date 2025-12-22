package service;

import model.Member;

import java.util.ArrayList;

public class MemberService {
    private ArrayList<Member> members = new ArrayList<>();


    // 추가
    public boolean add(Member m) {
        //id 중복 체크
        if (indexOfId(m.getId()) != -1) return false;
        members.add(m);
        return true;

    }

    // 읽기
    public void list() {
        if (members.isEmpty()) {
            System.out.println("회원이 없습니다.");
            return;
        }
        for (Member m : members) {
            System.out.println(m);
        }
    }

    // id로 찾기 (조회용)
    public Member findById(String id) {
        int idx = indexOfId(id);
        return (idx == -1) ? null : members.get(idx);
    }

    // 수정
    public boolean update(String id, String newPw, String newName, int newAge) {
        int idx = indexOfId(id);
        if (idx == -1) return false;

        Member m =members.get(idx);
        m.setPw(newPw);
        m.setName(newName);
        m.setAge(newAge);
        return true;
    }

    // 삭제
    public boolean delete(String id) {
        int idx = indexOfId(id);
        if (idx == -1) return false;

        members.remove(idx);
        return true;
    }

    private int indexOfId(String id) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(id)) return i;
        }
        return -1;
    }


}

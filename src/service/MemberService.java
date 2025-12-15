package service;

import model.Member;

import java.util.ArrayList;

public class MemberService {
    private ArrayList<Member> members = new ArrayList<>();
    
    
    // 추가
    public boolean add(Member m){
        //id 중복 체크
        for(Member member : members){
            if (member.getId().equals(m.getId())) return false;
        }
        members.add(m);
        return true;

    }

    // 읽기
    public void list(){
        if (members.isEmpty()){
            System.out.println("회원이 없습니다.");
            return;
        }
        for (Member m: members){
            System.out.println(m);
        }
    }

    // id로 찾기 (조회용)
    public Member findById(String id){
        for (Member m :members ){
            if (m.getId().equals(id)){
                return m;
            }
        }
        return null;
    }

    // 수정
    public boolean update(String id,String newPw,String newName, int newAge){
        Member m = findById(id);
        if(m == null){
            return false;
        }

        m.setPw(newPw);
        m.setName(newName);
        m.setAge(newAge);
        return true;
    }

    // 삭제
    public boolean delete(String id){
        Member m = findById(id);
        if (m == null){
            return false;
        }
        members.remove(m);
        return true;
    }


}

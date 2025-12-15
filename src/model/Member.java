package model;

public class Member {
    // 상태
    private String id;
    private String pw;
    private String name;
    private int age;

    // 생성자
    public Member(String id, String pw, String name, int age) {
        this.id = id;
        this.pw = pw;
        this.name = name;
        this.age = age;



    }

    // getter
    public String getId() {
        return id;
    }
    public String getPw() {
        return pw;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "id= " + id + ", name= " + name + ", age= " + age;
    }
}

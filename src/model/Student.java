package model;

public class Student {
    private int studentId;
    private String fullName;
    private String birth;
    private String gender;
    private int classId;

    public Student(int studentId, String fullName, String birth, String gender, int classId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.birth = birth;
        this.gender = gender;
        this.classId = classId;
    }

    public int getStudentId() { return studentId; }
    public String getFullName() { return fullName; }
    public String getBirth() { return birth; }
    public String getGender() { return gender; }
    public int getClassId() { return classId; }
}

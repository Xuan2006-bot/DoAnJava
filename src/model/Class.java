package model;

public class Class {
    private int classId;
    private String className;

    public Class(int classId, String className) {
        this.classId = classId;
        this.className = className;
    }

    public int getClassId() { return classId; }
    public String getClassName() { return className; }
}

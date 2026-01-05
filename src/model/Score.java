package model;

public class Score {
    private int scoreId;
    private int studentId;
    private int subjectId;
    private float score;

    public Score(int scoreId, int studentId, int subjectId, float score) {
        this.scoreId = scoreId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.score = score;
    }

    public int getScoreId() { return scoreId; }
    public int getStudentId() { return studentId; }
    public int getSubjectId() { return subjectId; }
    public float getScore() { return score; }
}

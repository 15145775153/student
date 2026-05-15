package com.student;

/**
 * Course 类 - 表示一门课程及其成绩
 *
 * @author 于政淇
 * @version 1.0
 */
public class Course {

    /** 课程名称 */
    private String courseName;

    /** 课程成绩 */
    private double score;

    /**
     * 构造方法
     *
     * @param courseName 课程名称
     * @param score      成绩
     */
    public Course(String courseName, double score) {
        this.courseName = courseName;
        this.score = score;
    }

    // ============= Getter & Setter =============

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    /**
     * 返回课程信息字符串
     *
     * @return 格式化课程信息
     */
    @Override
    public String toString() {
        return courseName + ": " + score;
    }
}

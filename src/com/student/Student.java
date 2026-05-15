package com.student;

import java.util.ArrayList;
import java.util.List;

/**
 * Student 抽象类 - 所有学生的基类
 * 包含公共属性：学号、姓名、年龄、班级、地址、各科成绩
 * 统计学生人数使用静态成员变量
 *
 * @author 于政淇
 * @version 1.0
 */
public abstract class Student {

    /** 所有学生总人数（静态成员，跨实例共享） */
    private static int totalCount = 0;

    /** 学号 */
    protected String studentId;

    /** 姓名 */
    protected String name;

    /** 年龄 */
    protected int age;

    /** 班级 */
    protected String className;

    /** 地址（组合关系） */
    protected Address address;

    /** 各科成绩列表（组合关系） */
    protected List<Course> courses;

    /**
     * 构造方法 - 创建新学生时，总人数自动加1
     *
     * @param studentId 学号
     * @param name      姓名
     * @param age       年龄
     * @param className 班级
     * @param address   地址
     */
    public Student(String studentId, String name, int age, String className, Address address) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.className = className;
        this.address = address;
        this.courses = new ArrayList<>();
        totalCount++;
    }

    /**
     * 获取所有学生总人数
     *
     * @return 总人数
     */
    public static int getTotalCount() {
        return totalCount;
    }

    /**
     * 当删除学生时，总人数减1（由系统调用）
     */
    public static void decreaseTotalCount() {
        if (totalCount > 0) {
            totalCount--;
        }
    }

    /**
     * 重置总人数（用于系统初始化或重建）
     *
     * @param count 新的总人数
     */
    public static void setTotalCount(int count) {
        totalCount = count;
    }

    /**
     * 添加课程成绩
     *
     * @param course 课程对象
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * 计算总成绩
     *
     * @return 所有课程成绩之和
     */
    public double getTotalScore() {
        double total = 0;
        for (Course c : courses) {
            total += c.getScore();
        }
        return total;
    }

    /**
     * 计算平均成绩
     *
     * @return 平均分，课程数为0时返回0
     */
    public double getAverageScore() {
        if (courses.isEmpty()) return 0;
        return getTotalScore() / courses.size();
    }

    /**
     * 抽象方法：获取学生类型描述
     *
     * @return 学生类型字符串（本科生/研究生）
     */
    public abstract String getStudentType();

    /**
     * 抽象方法：显示详细信息（子类实现各自特有字段）
     */
    public abstract void displayDetail();

    // ============= Getter & Setter =============

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    /**
     * 基础信息字符串（供子类 toString 使用）
     *
     * @return 基础信息
     */
    @Override
    public String toString() {
        return String.format("[%s] 学号:%s  姓名:%s  年龄:%d  班级:%s  地址:%s  总分:%.1f",
                getStudentType(), studentId, name, age, className, address, getTotalScore());
    }
}

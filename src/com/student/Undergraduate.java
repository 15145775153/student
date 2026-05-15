package com.student;

/**
 * Undergraduate 类 - 本科生（继承 Student）
 * 额外属性：专业
 *
 * @author 于政淇
 * @version 1.0
 */
public class Undergraduate extends Student {

    /** 本科生人数（静态成员） */
    private static int undergraduateCount = 0;

    /** 专业 */
    private String major;

    /**
     * 构造方法
     *
     * @param studentId 学号
     * @param name      姓名
     * @param age       年龄
     * @param className 班级
     * @param address   地址
     * @param major     专业
     */
    public Undergraduate(String studentId, String name, int age,
                         String className, Address address, String major) {
        super(studentId, name, age, className, address);
        this.major = major;
        undergraduateCount++;
    }

    /**
     * 获取本科生人数
     *
     * @return 本科生总数
     */
    public static int getUndergraduateCount() {
        return undergraduateCount;
    }

    /**
     * 删除本科生时减少计数
     */
    public static void decreaseCount() {
        if (undergraduateCount > 0) {
            undergraduateCount--;
        }
    }

    /**
     * 重置计数（用于系统重建）
     *
     * @param count 新计数
     */
    public static void setUndergraduateCount(int count) {
        undergraduateCount = count;
    }

    /**
     * 获取学生类型
     *
     * @return "本科生"
     */
    @Override
    public String getStudentType() {
        return "本科生";
    }

    /**
     * 显示本科生详细信息
     */
    @Override
    public void displayDetail() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║            本科生详细信息                  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  学号    : %-30s║%n", studentId);
        System.out.printf("║  姓名    : %-30s║%n", name);
        System.out.printf("║  年龄    : %-30d║%n", age);
        System.out.printf("║  班级    : %-30s║%n", className);
        System.out.printf("║  专业    : %-30s║%n", major);
        System.out.printf("║  地址    : %-30s║%n", address);
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  课程成绩：                                ║");
        if (courses.isEmpty()) {
            System.out.println("║    （暂无成绩）                            ║");
        } else {
            for (Course c : courses) {
                System.out.printf("║    %-38s║%n", c.toString());
            }
        }
        System.out.printf("║  总成绩  : %-30.1f║%n", getTotalScore());
        System.out.printf("║  平均分  : %-30.1f║%n", getAverageScore());
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ============= Getter & Setter =============

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    @Override
    public String toString() {
        return super.toString() + "  专业:" + major;
    }
}

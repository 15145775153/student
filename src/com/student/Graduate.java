package com.student;

/**
 * Graduate 类 - 研究生（继承 Student）
 * 额外属性：导师、研究方向
 *
 * @author 于政淇
 * @version 1.0
 */
public class Graduate extends Student {

    /** 研究生人数（静态成员） */
    private static int graduateCount = 0;

    /** 导师 */
    private String supervisor;

    /** 研究方向 */
    private String researchDirection;

    /**
     * 构造方法
     *
     * @param studentId         学号
     * @param name              姓名
     * @param age               年龄
     * @param className         班级
     * @param address           地址
     * @param supervisor        导师
     * @param researchDirection 研究方向
     */
    public Graduate(String studentId, String name, int age,
                    String className, Address address,
                    String supervisor, String researchDirection) {
        super(studentId, name, age, className, address);
        this.supervisor = supervisor;
        this.researchDirection = researchDirection;
        graduateCount++;
    }

    /**
     * 获取研究生人数
     *
     * @return 研究生总数
     */
    public static int getGraduateCount() {
        return graduateCount;
    }

    /**
     * 删除研究生时减少计数
     */
    public static void decreaseCount() {
        if (graduateCount > 0) {
            graduateCount--;
        }
    }

    /**
     * 重置计数（用于系统重建）
     *
     * @param count 新计数
     */
    public static void setGraduateCount(int count) {
        graduateCount = count;
    }

    /**
     * 获取学生类型
     *
     * @return "研究生"
     */
    @Override
    public String getStudentType() {
        return "研究生";
    }

    /**
     * 显示研究生详细信息
     */
    @Override
    public void displayDetail() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║            研究生详细信息                  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  学号    : %-30s║%n", studentId);
        System.out.printf("║  姓名    : %-30s║%n", name);
        System.out.printf("║  年龄    : %-30d║%n", age);
        System.out.printf("║  班级    : %-30s║%n", className);
        System.out.printf("║  导师    : %-30s║%n", supervisor);
        System.out.printf("║  研究方向: %-30s║%n", researchDirection);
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

    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }

    public String getResearchDirection() { return researchDirection; }
    public void setResearchDirection(String researchDirection) { this.researchDirection = researchDirection; }

    @Override
    public String toString() {
        return super.toString() + "  导师:" + supervisor + "  研究方向:" + researchDirection;
    }
}

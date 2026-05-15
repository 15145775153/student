package com.student;

import java.util.*;

/**
 * StudentSystem 类 - 简易学生信息管理系统核心逻辑
 * 提供增、删、改、查、排序、统计等功能
 * 最大容量为 MAX_CAPACITY 个学生
 *
 * @author 于政淇
 * @version 1.0
 */
public class StudentSystem {

    /** 系统最大容量 */
    private static final int MAX_CAPACITY = 100;

    /** 学生列表（存储所有学生，支持多态） */
    private List<Student> students;

    /**
     * 构造方法：初始化系统，并加载示例数据
     */
    public StudentSystem() {
        students = new ArrayList<>();
        loadSampleData();
    }

    /**
     * 获取学生列表（用于UI展示）
     * @return 学生列表
     */
    public List<Student> getStudents() {
        return students;
    }

    /**
     * 按学号查找学生（公开方法）
     * @param studentId 学号
     * @return 找到返回 Student，否则返回 null
     */
    public Student findById(String studentId) {
        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                return s;
            }
        }
        return null;
    }

    /**
     * 添加学生（公开方法）
     * @param student 学生对象
     * @return 是否添加成功
     */
    public boolean addStudent(Student student) {
        if (students.size() >= MAX_CAPACITY) {
            return false;
        }
        if (findById(student.getStudentId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * 删除学生（公开方法）
     * @param studentId 学号
     * @return 是否删除成功
     */
    public boolean deleteStudent(String studentId) {
        Student student = findById(studentId);
        if (student == null) {
            return false;
        }
        students.remove(student);
        Student.decreaseTotalCount();
        if (student instanceof Undergraduate) {
            Undergraduate.decreaseCount();
        } else if (student instanceof Graduate) {
            Graduate.decreaseCount();
        }
        return true;
    }

    // ==================== 示例数据 ====================

    /**
     * 加载示例数据，便于演示和测试
     */
    private void loadSampleData() {
        // 本科生示例
        Address addr1 = new Address("江西省", "南昌市", "红谷滩大道", "999号");
        Undergraduate u1 = new Undergraduate("20240001", "张三", 20, "计算机2401", addr1, "计算机科学与技术");
        u1.addCourse(new Course("高等数学", 88));
        u1.addCourse(new Course("Java程序设计", 92));
        u1.addCourse(new Course("数据结构", 85));

        Address addr2 = new Address("湖南省", "长沙市", "麓山南路", "100号");
        Undergraduate u2 = new Undergraduate("20240002", "李四", 21, "软件工程2401", addr2, "软件工程");
        u2.addCourse(new Course("高等数学", 76));
        u2.addCourse(new Course("Java程序设计", 80));
        u2.addCourse(new Course("数据结构", 73));

        Address addr3 = new Address("广东省", "深圳市", "科技园路", "1号");
        Undergraduate u3 = new Undergraduate("20240003", "王五", 19, "计算机2402", addr3, "人工智能");
        u3.addCourse(new Course("高等数学", 95));
        u3.addCourse(new Course("Java程序设计", 98));
        u3.addCourse(new Course("数据结构", 90));

        students.add(u1);
        students.add(u2);
        students.add(u3);

        // 研究生示例
        Address addr4 = new Address("北京市", "海淀区", "中关村大街", "5号");
        Graduate g1 = new Graduate("20230001", "赵六", 24, "计算机研究生2301",
                addr4, "李明教授", "机器学习");
        g1.addCourse(new Course("算法设计与分析", 91));
        g1.addCourse(new Course("计算机视觉", 87));

        Address addr5 = new Address("上海市", "浦东新区", "张江高科技园区", "88号");
        Graduate g2 = new Graduate("20230002", "钱七", 25, "软件工程研究生2301",
                addr5, "王教授", "分布式系统");
        g2.addCourse(new Course("分布式系统", 89));
        g2.addCourse(new Course("云计算", 93));

        students.add(g1);
        students.add(g2);
    }
}
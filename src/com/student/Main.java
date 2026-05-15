package com.student;

import javax.swing.SwingUtilities;

/**
 * Main 类 - 程序入口
 * 启动简易学生信息管理系统（Swing GUI版本）
 *
 * @author 于政淇
 * @version 1.0
 */
public class Main {

    /**
     * 程序主入口
     *
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        // 在事件调度线程中启动Swing GUI
        SwingUtilities.invokeLater(() -> {
            new StudentSystemGUI().setVisible(true);
        });
    }
}
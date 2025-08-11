package com.xp.Demo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

/**
 * 完成一个mini版本的学生管理系统(MODEL2模式)
 * 1、查询任务
 * 2、添加功能
 */
public class StuManage2 extends JFrame implements ActionListener {
    // 定义组件
    JPanel jp1, jp2;
    JLabel jl1;
    JButton jb1, jb2, jb3, jb4;
    JTable jt;
    JScrollPane jsp;
    JTextField jtf;
    // 作为成员变量，解决内存泄露
    StuModel sm;

    public static void main(String[] args) {
        new StuManage2();
    }

    // 构造函数
    public StuManage2() {
        jp1 = new JPanel();
        jtf = new JTextField(10);
        jb1 = new JButton("查询");
        jb1.addActionListener(this);
        jl1 = new JLabel("请输入名字");

        // 把各个空间加入列
        jp1.add(jl1);
        jp1.add(jtf);
        jp1.add(jb1);
        jp2 = new JPanel();
        jb2 = new JButton("添加");
        jb2.addActionListener(this);
        jb3 = new JButton("修改");
        jb3.addActionListener(this);
        jb4 = new JButton("删除");
        jb4.addActionListener(this);

        // 把各个按钮加入到jp2中
        jp2.add(jb2);
        jp2.add(jb3);
        jp2.add(jb4);

        // 创建一个数据模型对象
        try {
            sm = new StuModel();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        // 初始化JTable
        jt = new JTable(sm);

        // 初始化jsp JScrollPane
        jsp = new JScrollPane(jt);

        // 把jsp放入到jframe
        this.add(jsp);
        this.add(jp1, "North");
        this.add(jp2, "South");

        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jb1) {
            // 因为把对表的数据封装到StuModel中，我们就可以比较简单的完成查询
            String name = this.jtf.getText().trim();
            // 写一个SQL语句
            // String sql = "select * from stu where stuName='" + name + "'";
            String sql = "select * from stu where stuName like '%" + name + "%'";
            System.out.println(sql);
            // 构建新的数据模型类，并更新
            try {
                sm = new StuModel(sql);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            // 更新JTable
            jt.setModel(sm);
        }
        // 用户点击添加时
        else if (e.getSource() == jb2) {
            StuAddDialog sa = new StuAddDialog(this, "添加学生", true);
            // 重新再获得新的数据模型
            // 构建新的数据模型类，并更新
            try {
                sm = new StuModel();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            // 更新JTable
            jt.setModel(sm);
        }
        // 用户修改数据
        else if (e.getSource() == jb3) {
            int rowNum = this.jt.getSelectedRow();
            if (rowNum == -1) {
                // 提示
                JOptionPane.showMessageDialog(this, "请选择一行", "提示", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // 显示修改对话框
            new StuUpdDialog(this, "修改学生信息", true, sm, rowNum);

            // 更新数据模型
            try {
                sm = new StuModel();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            // 更新JTable
            jt.setModel(sm);
        }

        // 用户点击删除时，删除一条选中的数据
        else if (e.getSource() == jb4) {
            // 1、得到学生的ID号
            // getSelectedRow会返回用户点中的行
            // 如果该用户一行都没有选择，就会返回-1
            int rowNum = this.jt.getSelectedRow();
            if (rowNum == -1) {
                // 提示
                JOptionPane.showMessageDialog(this, "请选择一行", "提示", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            // 得到学生编号
            String stuId = (String) sm.getValueAt(rowNum, 0);
            // 创建一个sql语句
            String sql = "delete from stu where stuid=?";
            String[] paras = {stuId};
            StuModel temp = null;
            try {
                temp = new StuModel();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            if (temp.updStu(sql, paras)) {
                JOptionPane.showMessageDialog(this, "删除数据成功", "删除数据提示", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "删除数据失败", "删除数据提示", JOptionPane.ERROR_MESSAGE);
            }

            // 更新数据模型
            try {
                sm = new StuModel();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            // 更新JTable
            jt.setModel(sm);
        }
    }
}
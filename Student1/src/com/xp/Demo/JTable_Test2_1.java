package com.xp.Demo;

import javax.swing.*;
import java.sql.*;
import java.util.Vector;

/**
 * JTable的使用，从MySQL数据库中取数据
 */

public class JTable_Test2_1 extends JFrame {
    //定义一些控件
    JPanel jp1, jp2;
    JLabel jl1;
    JButton jb1, jb2, jb3, jb4;
    JTable jt;
    JScrollPane jsp;
    JTextField jtf;

    //rowData用来存放行数据、columnNames存放列名
    Vector rowData, columnNames;

    //定义操作数据库部分
    PreparedStatement ps = null;
    Connection ct = null;
    ResultSet rs = null;

    public static void main(String[] args) {
        new JTable_Test2_1();
    }

    //构造函数
    public JTable_Test2_1() {
        jp1 = new JPanel();
        jtf = new JTextField(10);
        jb1 = new JButton("查询");
        jl1 = new JLabel("请输入名字");

        jp1.add(jl1);
        jp1.add(jtf);
        jp1.add(jb1);

        jp2 = new JPanel();
        jb2 = new JButton("添加");
        jb3 = new JButton("删除");
        jb4 = new JButton("修改");

        jp2.add(jb2);
        jp2.add(jb3);
        jp2.add(jb4);

        columnNames = new Vector<>();
        //设置列名
        columnNames.add("学号");
        columnNames.add("名字");
        columnNames.add("性别");
        columnNames.add("年龄");
        columnNames.add("籍贯");
        columnNames.add("系别");

        //rowData可以存放多行
        rowData = new Vector<>();

        try {
            //加载MySQL数据库驱动
            //Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Class.forName("com.mysql.jdbc.Driver");
            //创建连接
            //ct = DriverManager.getConnection("jdbc:sqlserver://127.0.0.1:1433;databaseName=test;user=sa;password=sa;");
            ct = DriverManager.getConnection("jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8", "root", "123456");
            if(!ct.isClosed()){
                System.out.println("数据库连接成功");
            }else{
                System.out.println("数据库连接失败");
            }
            //创建Statement
            ps = ct.prepareStatement("select * from stu");
            rs = ps.executeQuery();
            while (rs.next()) {
                Vector hang = new Vector<>();
                hang.add(rs.getString(1));
                hang.add(rs.getString(2));
                hang.add(rs.getString(3));
                hang.add(rs.getInt(4));
                hang.add(rs.getString(5));
                hang.add(rs.getString(6));
                rowData.add(hang);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (ct != null) ct.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        //初始化JTable
        jt = new JTable(rowData, columnNames);

        //初始化JScrollPane
        jsp = new JScrollPane(jt);

        //把jsp放入到JFrame
        this.add(jsp);
        this.add(jp1, "North");
        this.add(jp2, "South");

        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}

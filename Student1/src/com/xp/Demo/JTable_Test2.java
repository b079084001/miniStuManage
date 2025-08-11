package com.xp.Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.*;

/**
 * JTable的使用，从MySQL数据库中取数据
 */
public class JTable_Test2 extends JFrame {
    //定义组件
    //rowData用来存放行数据、columnNames存放列名
    Vector rowData, columnNames;
    JTable jt = null;
    JScrollPane jsp = null;

    //定义操作数据库需要的组件
    PreparedStatement ps = null;
    Connection ct = null;
    ResultSet rs = null;

    public static void main(String[] args) {
        new JTable_Test2();
    }

    public JTable_Test2() {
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
//            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Class.forName("com.mysql.jdbc.Driver");
            //创建连接
//          ct = DriverManager.getConnection("jdbc:sqlserver://127.0.0.1:1433;databaseName=test;user=sa;password=sa;");
            ct = DriverManager.getConnection("jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8", "root", "123456");
            if (!ct.isClosed()) {
                System.out.println("数据库连接成功");
            } else {
                System.out.println("数据库连接失败");
            }

            ps = ct.prepareStatement("select * from stu");
            rs = ps.executeQuery();

            while (rs.next()) {
                Vector hang = new Vector();
                hang.add(rs.getString(1));
                hang.add(rs.getString(2));
                hang.add(rs.getString(3));
                hang.add(rs.getInt(4));
                hang.add(rs.getString(5));
                hang.add(rs.getString(6));
                //加入rowData
                rowData.add(hang);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (ct != null) {
                    ct.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        //初始化JTable
        jt = new JTable(rowData, columnNames);

        //初始化jsp JScrollPane
        jsp = new JScrollPane(jt);

        //把jsp放入到jframe
        this.add(jsp);

        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}

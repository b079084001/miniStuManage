package com.xp.Demo;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.sql.*;
import java.util.Vector;

/**
 * 这是一个stu表的模型
 * 可以把对student表的各种操作封装到该模型中
 */
public class StuModel extends AbstractTableModel {
    // rowData用来存放行数据、columnNames存放列名
    Vector rowData, columnNames;
    // 定义操作数据库需要的组件
    PreparedStatement ps = null;
    Connection ct = null;
    ResultSet rs = null;
    // 创建连接对象
    // String sqlDriver="com.microsoft.sqlserver.jdbc.SQLServerDriver";
    //  String url="jdbc:sqlserver://127.0.0.1:1433;databaseName=stussystem;user=sa;password=sa;";
    String driver = "com.mysql.jdbc.Driver";
    String url = "jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8";
    String user = "root";
    String password = "123456";


    // 添加学生(增、删、改)
    public boolean updStu(String sql, String[] paras) {
        boolean b = true;
        try {
            // 1、加载驱动
            Class.forName(driver);
            // 2、得到连接
            // ct = DriverManager.getConnection(url);
            ct = DriverManager.getConnection(url, user, password);
            // 3、创建ps
            ps = ct.prepareStatement(sql);
            // 给ps的问号赋值
            for (int i = 0; i < paras.length; i++) {
                ps.setString(i + 1, paras[i]);
            }

            // 4、执行操作
            if (ps.executeUpdate() != 1) {
                b = false;
            }

        } catch (Exception e) {
            b = false;
            JOptionPane.showMessageDialog(null, "数据源错误或数据库用户名、密码错误", "数据库连接错误提示", JOptionPane.ERROR_MESSAGE);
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
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        }
        return b;
    }

    public void init(String sql) {
        if (sql == "" || sql.equals(null)) {
            sql = "select * from stu";
        }
        // 中间
        columnNames = new Vector<>();
        // 设置列名
        columnNames.add("学号");
        columnNames.add("名字");
        columnNames.add("性别");
        columnNames.add("年龄");
        columnNames.add("籍贯");
        columnNames.add("系别");

        rowData = new Vector<>();
        // rowData可以存放多行
        try {
            // 1、加载驱动
            Class.forName(driver);
            // 2、得到连接
            // ct = DriverManager.getConnection(url);
            ct = DriverManager.getConnection(url, user, password);

            ps = ct.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Vector hang = new Vector();
                hang.add(rs.getString(1));
                hang.add(rs.getString(2));
                hang.add(rs.getString(3));
                hang.add(rs.getInt(4));
                hang.add(rs.getString(5));
                hang.add(rs.getString(6));
                // 加入rowData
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
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    // 构造函数,用于初始我们的数据模型
    public StuModel(String sql) throws SQLException {
        this.init(sql);
    }

    // 构造函数
    public StuModel() throws SQLException {
        this.init("");
    }

    // 得到共有多少列
    public int getColumnCount() {
        return this.columnNames.size();
    }

    public String getColumnName(int column) {
        return (String) this.columnNames.get(column);
    }

    // 得到共有多少行
    public int getRowCount() {
        return this.rowData.size();
    }

    // 得到某行某列的数据
    public Object getValueAt(int rowIndex, int columnIndex) {
        return ((Vector) this.rowData.get(rowIndex)).get(columnIndex);
    }
}
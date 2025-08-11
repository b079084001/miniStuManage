package com.xp.Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// 数据库操作的类
public class SqlHelper {
    // 定义操作数据库部分
    PreparedStatement ps = null;
    Connection ct = null;
    ResultSet rs = null;

    // 创建连接对象
    String driver = "com.mysql.jdbc.Driver";
    String url = "jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8";
    String user = "root";
    String password = "123456";

    // 关闭数据库资源
    public void close() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (ct != null) ct.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet queryExecute(String sql) {
        try {
            // 加载驱动
            Class.forName(driver);
            // 注册驱动程序，打开连接对象
            ct = DriverManager.getConnection(url, user, password);
            // 创建ps
            ps = ct.prepareStatement(sql);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            this.close();
        }
        return rs;
    }

    // 查询
    public ResultSet queryExecute(String sql, String[] params) {
        try {
            // 加载驱动
            Class.forName(driver);
            // 注册驱动程序，打开连接对象
            ct = DriverManager.getConnection(url, user, password);
            // 创建ps
            ps = ct.prepareStatement(sql);
            // 给ps的问号赋值，不然会报No value specified for parameter 1
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 这里不能关闭资源

        }
        return rs;
    }

    //(增、删、改)学生
    public boolean updExecute(String sql, String[] params) {
        boolean b = true;
        try {
            // 加载驱动
            Class.forName(driver);
            // 注册驱动程序，打开连接对象
            ct = DriverManager.getConnection(url, user, password);
            // 创建ps
            ps = ct.prepareStatement(sql);
            // 给ps的问号赋值
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            // 执行操作
            if (ps.executeUpdate() != 1) {
                b = false;
            }
        } catch (Exception e) {
            b = false;
            e.printStackTrace();
        } finally {
            this.close();
        }
        return b;
    }
}

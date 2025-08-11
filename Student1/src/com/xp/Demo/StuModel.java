package com.xp.Demo;

import javax.swing.table.AbstractTableModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

/**
 * 数据模型
 * 查询学生信息
 */
public class StuModel extends AbstractTableModel {
    //rowData用来存放行数据、columnNames存放列名
    Vector rowData, columnNames;

    //定义操作数据库部分
    PreparedStatement ps = null;
    Connection ct = null;
    ResultSet rs = null;

    public void init(String sql) {
        if (sql == "" || sql.equals(null)) {
            sql = "select * from stu";
        }

        //中间部分
        columnNames = new Vector();
        //设置列名
        columnNames.add("学号");
        columnNames.add("名字");
        columnNames.add("性别");
        columnNames.add("年龄");
        columnNames.add("籍贯");
        columnNames.add("系别");

        //rowData可以存放多行
        rowData = new Vector();

        try {
            //加载MySQL数据库驱动
            Class.forName("com.mysql.jdbc.Driver");
            //创建连接
            String url = "jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8";
            ct = DriverManager.getConnection(url, "root", "123456");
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
    }


    //构造函数，初始化数据模型
    public StuModel() {
        this.init("");
    }

    //通过传递的SQL语句来获得数据模型
    public StuModel(String sql) {
        this.init(sql);
    }

    @Override
    //得到多少行
    public int getRowCount() {
        //System.out.println("返回多少行");
        return this.rowData.size();
    }

    @Override
    //得到多少列
    public int getColumnCount() {
        //System.out.println("返回多少列");
        return this.columnNames.size();
    }

    @Override
    //得到某行某列的数据
    public Object getValueAt(int row, int column) {
        //System.out.println("返回某行某列数据");
        return ((Vector) this.rowData.get(row)).get(column);
    }

    @Override
    //按住ctrl+o调出重写
    public String getColumnName(int column) {
        return (String) this.columnNames.get(column);
    }
}

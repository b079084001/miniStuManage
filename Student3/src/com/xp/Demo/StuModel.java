package com.xp.Demo;

import javax.swing.table.AbstractTableModel;
import java.sql.*;
import java.util.Vector;

public class StuModel extends AbstractTableModel {
    // rowData用来存放行数据、columnNames存放列名
    Vector rowData, columnNames;


    // 学生（增、删、改）
    public boolean updStu(String sql, String[] params) {
        // 创建一个sqlHelper(如果不考虑程序并发性，可以把sqlHelper做成静态的或单态的)
        SqlHelper sqlHelper = new SqlHelper();
        return sqlHelper.updExecute(sql, params);
    }

    // 学生（查询），本质是初始化
    public void queryStu(String sql, String[] params) {
        SqlHelper sqlHelper = null;
        // 中间部分
        columnNames = new Vector<>();
        // 设置列名
        columnNames.add("学号");
        columnNames.add("名字");
        columnNames.add("性别");
        columnNames.add("年龄");
        columnNames.add("籍贯");
        columnNames.add("系别");

        // rowData可以存放多行
        rowData = new Vector<>();

        try {
            sqlHelper = new SqlHelper();
            ResultSet rs = sqlHelper.queryExecute(sql, params);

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
            sqlHelper.close();
        }
    }


    // 构造函数，初始化数据模型
    public StuModel() {
    }


    @Override
    // 得到多少行
    public int getRowCount() {
        // System.out.println("返回多少行");
        return this.rowData.size();
    }

    @Override
    // 得到多少列
    public int getColumnCount() {
        // System.out.println("返回多少列");
        return this.columnNames.size();
    }

    @Override
    // 得到某行某列的数据
    public Object getValueAt(int row, int column) {
        // System.out.println("返回某行某列数据");
        return ((Vector) this.rowData.get(row)).get(column);
    }

    @Override
    // 按住ctrl+o调出重写
    public String getColumnName(int column) {
        return (String) this.columnNames.get(column);
    }
}

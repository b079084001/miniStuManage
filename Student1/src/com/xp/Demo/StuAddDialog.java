package com.xp.Demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

/**
 * 添加学生信息
 */
public class StuAddDialog extends JDialog implements ActionListener {
    //定义swing组件
    JLabel jl1, jl2, jl3, jl4, jl5, jl6;
    JButton jb1, jb2;
    JTextField jtf1, jtf2, jtf3, jtf4, jtf5, jtf6;
    JPanel jp1, jp2, jp3;

    //owner它的父窗口
    //tile窗口名
    //model指定是模式窗口，还是非模式的窗口
    public StuAddDialog(Frame owner, String title, boolean model) {
        super(owner, title, model);//调用父类构造方法，达到模式对话框效果
        jl1 = new JLabel("学号");
        jl2 = new JLabel("姓名");
        jl3 = new JLabel("性别");
        jl4 = new JLabel("年龄");
        jl5 = new JLabel("籍贯");
        jl6 = new JLabel("系别");

        jtf1 = new JTextField();
        jtf2 = new JTextField();
        jtf3 = new JTextField();
        jtf4 = new JTextField();
        jtf5 = new JTextField();
        jtf6 = new JTextField();

        jb1 = new JButton("添加");
        jb1.addActionListener(this);
        //注册监听
        jb2 = new JButton("取消");
        jb2.addActionListener(this);


        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();

        //设置布局
        jp1.setLayout(new GridLayout(6, 1));
        jp2.setLayout(new GridLayout(6, 1));

        //添加组件
        jp1.add(jl1);
        jp1.add(jl2);
        jp1.add(jl3);
        jp1.add(jl4);
        jp1.add(jl5);
        jp1.add(jl6);

        jp2.add(jtf1);
        jp2.add(jtf2);
        jp2.add(jtf3);
        jp2.add(jtf4);
        jp2.add(jtf5);
        jp2.add(jtf6);

        jp3.add(jb1);
        jp3.add(jb2);

        this.add(jp1, BorderLayout.WEST);
        this.add(jp2, BorderLayout.CENTER);
        this.add(jp3, BorderLayout.SOUTH);


        //展现
        this.setSize(300, 250);
//		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jb1) {
            //对用户点击添加按钮后的响应动作
            //连接数据库
            Connection conn = null;
            Statement stmt = null;
            ResultSet rs = null;
            PreparedStatement pstmt = null;
            //连接数据库,判断用户是否合法
            try {
                //1.加载驱动
                Class.forName("com.mysql.jdbc.Driver");
                //2.创建连接对象
                String url = "jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8";
                //3.注册驱动程序，打开连接对象
                conn = DriverManager.getConnection(url, "root", "123456");

                //4.获取语句对象
                //stmt=conn.createStatement();

                //与编译语句对象
                //String strsql = "insert into stu values(?,?,?,?,?,?)";
                String strsql = "replace into stu values(?,?,?,?,?,?)";
                pstmt = conn.prepareStatement(strsql);

                //给参数赋值
                pstmt.setString(1, jtf1.getText());
                pstmt.setString(2, jtf2.getText());
                pstmt.setString(3, jtf3.getText());
//                pstmt.setInt(4,Integer.parseInt(jtf4.getText()));
                pstmt.setString(4, jtf4.getText());
                pstmt.setString(5, jtf5.getText());
                pstmt.setString(6, jtf6.getText());

                //5.执行操作
                pstmt.executeUpdate();
                this.dispose();//关闭添加学生对话框

            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            } catch (SQLException e1) {
                e1.printStackTrace();
            } finally {
                //6.释放语句对象，连接对象
                try {
                    if (rs != null) rs.close();
                    if (stmt != null) stmt.close();
                    if (conn != null) conn.close();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }

        } else if (e.getSource() == jb2) {
            this.dispose();
        }
    }
}

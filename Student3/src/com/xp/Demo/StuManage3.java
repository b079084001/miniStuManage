package com.xp.Demo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StuManage3 extends JFrame implements ActionListener {
    //定义一些控件
    JTable jt;
    JScrollPane jsp;

    JPanel jp1, jp2;
    JLabel jl1;
    JButton jb1, jb2, jb3, jb4;
    JTextField jtf;

    //作为成员变量，解决内存泄露
    StuModel sm;

    public static void main(String[] args) {
        StuManage3 test = new StuManage3();
    }

    //构造函数
    public StuManage3() {
        //定义面板1
        jp1 = new JPanel();
        jl1 = new JLabel("请输入名字");
        jtf = new JTextField(10);
        jb1 = new JButton("查询");
        jb1.addActionListener(this);

        jp1.add(jl1);
        jp1.add(jtf);
        jp1.add(jb1);

        //定义面板2
        jp2 = new JPanel();
        jb2 = new JButton("添加");
        jb2.addActionListener(this);
        jb3 = new JButton("修改");
        jb3.addActionListener(this);
        jb4 = new JButton("删除");
        jb4.addActionListener(this);

        jp2.add(jb2);
        jp2.add(jb3);
        jp2.add(jb4);

        //创建一个数据模型对象
        sm = new StuModel();
        String[] params = {"1"};
        sm.queryStu("select * from stu where 1=?", params);
        //初始化JTable
        jt = new JTable(sm);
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

    @Override
    public void actionPerformed(ActionEvent arg0) {
        if (arg0.getSource() == jb1) {
            System.out.println("用户点击查询");
            //因为把对表的数据封装到StuModel中，就可以比较简单的完成查询
            String name = this.jtf.getText().trim();
            //SQL语句
            //String sql = "select * from stu where stuName = ?";
            String sql = "select * from stu where stuName like concat('%',?,'%')";

            String[] params = {name};

            if (name.equals("")) {
                sql = "select * from stu where 1 = ?";
                params = new String[]{"1"};
            }

            //构建新的数据模型类
            sm = new StuModel();
            sm.queryStu(sql, params);
            jt.setModel(sm);
        }
        //当用户点击添加
        else if (arg0.getSource() == jb2) {
            //模式窗口，不操作子窗口，无法操作其他
            com.xp.Demo.StuAddDialog sa = new com.xp.Demo.StuAddDialog(this, "添加学生", true);

            //重新再获得新的数据模型
            //构建新的模型数据，并更新
            sm = new StuModel();
            String[] params1 = {"1"};
            sm.queryStu("select * from stu where 1=?", params1);
            //更新JTable
            jt.setModel(sm);
        } else if (arg0.getSource() == jb3) {
            //用户希望修改
            int rowNum = this.jt.getSelectedRow();
            if (rowNum == -1) {
                //提示
                JOptionPane.showMessageDialog(this, "请选择一行");
                return;
            }
            //显示修改对话框
            new StuUpdDialog(this, "修改学生", true, sm, rowNum);
            //重新再获得新的数据模型
            //构建新的模型数据，并更新
            sm = new StuModel();
            String[] params1 = {"1"};
            sm.queryStu("select * from stu where 1=?", params1);
            //更新JTable
            jt.setModel(sm);

        } else if (arg0.getSource() == jb4) {
            //说明用户希望删除记录
            //1.得到该学生的id
            //getSelectedRow会返回用户点中的行
            //如果该用户一行都没选择，就返回-1
            int rowNum = this.jt.getSelectedRow();
            if (rowNum == -1) {
                //提示
                JOptionPane.showMessageDialog(this, "请选择一行");
                return;
            }

            //得到学生编号
            String stuId = (String) sm.getValueAt(rowNum, 0);
            System.out.println("id=" + stuId);

            //创建一个sql
            String sql = "delete from stu where stuId=?";
            String[] params = {stuId};

            StuModel temp = new StuModel();
            temp.updStu(sql, params);

            //构建新的模型数据，并更新
            sm = new StuModel();
            String[] params1 = {"1"};
            sm.queryStu("select * from stu where 1=?", params1);
            //更新JTable
            jt.setModel(sm);
        }
    }
}

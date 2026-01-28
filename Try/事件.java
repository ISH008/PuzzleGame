package Try;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class 事件 {
    public static void main(String[] args) {
        JFrame j = new JFrame();
        j.setSize(600,600);
        j.setTitle("点击事件");
        j.setAlwaysOnTop(true);
        j.setLocationRelativeTo(null);
        j.setDefaultCloseOperation(3);
        j.setLayout(null);

        j.setVisible(true);

        //创建一个按钮对象
        JButton btn = new JButton("点我");
        btn.setBounds(0,0,150,50);
        btn.addActionListener(new ActionListener() { //匿名内部类
            @Override   //重写的是ActionListenerd 匿名内部类 的方法
            public void actionPerformed(ActionEvent e) {
                System.out.println("你点击了我");
            }
        });

        j.getContentPane().add(btn);  //显示按钮


    }
}

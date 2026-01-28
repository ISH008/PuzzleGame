package function;

import javax.swing.*;

public class RegisterJFrame extends JFrame {
    //注册界面
    public RegisterJFrame(){
        this.setSize(488,500);
        this.setTitle("注册界面");
        //设置页面置于图层最上方（不会被别的软件盖住）
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式(Ctrl+B看源码，3代表一种关闭模式）
        //也可替代为 this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        this.setDefaultCloseOperation(3);
        this.setVisible(true);
    }
}

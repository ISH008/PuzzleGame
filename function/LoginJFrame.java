package function;

import javax.swing.*;

public class LoginJFrame extends JFrame {
    //登录界面
       public LoginJFrame(){
           initFrame(); //初始化登录界面

           JTextField yhm = new JTextField();
           yhm.setBounds(0,0,200,30);
           this.getContentPane().add(yhm);

           this.setVisible(true);
       }

    private void initFrame() {
        this.setSize(488,430);
        this.setTitle("登录界面");
        //设置页面置于图层最上方（不会被别的软件盖住）
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式,也可替代为 this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        this.setDefaultCloseOperation(3);
    }

}

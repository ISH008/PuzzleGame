package function;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    //JFrame:界面，窗体。子类也表示界面，窗体。
    //规定GameJFrame这个界面作为游戏的主界面
    //和游戏相关逻辑都写在这个类中(代码可以分类了)

    int[][] data = new int[4][4];

    //记录空白方块（15）在二维数组中的位置
    int x;
    int y;

    //定义一个二维数组，存储正确的数据
    int[][] win = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };

    //统计移动次数
    int step = 0;

    //创建选项下面的条件对象
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reloginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem accountItem = new JMenuItem("公众号");

    public GameJFrame() { //构造方法可用于初始化

        //Ctrl+Alt+M快捷键生成方法
        initJFrame();  //初始化界面

        //初始化菜单
        initJMenuBar();

        //初始化图片数据(打乱图片）
        initData();

        //初始化图片
        initImage();

        //显示界面
        this.setVisible(true);
    }

    private void initData() {
        //1.定义一个一维数组
        int[] temperArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};

        //遍历数组，得到每一个元素，拿着每一个元素跟随机索引上的数据进行交换
        Random r = new Random();
        for (int i = 0; i < temperArr.length; i++) {
            int index = r.nextInt(temperArr.length);
            //用遍历到的每个数据跟随机索引上的数据进行交换
            int temp = temperArr[i];
            temperArr[i] = temperArr[index];
            temperArr[index] = temp;
        }

        //添加到二维数组中

        for (int i = 0; i < temperArr.length; i++) {
            if (temperArr[i] == 0) {  //**********************数组初始化时，默认值为0**********************
                x = i / 4;
                y = i % 4;
            }
                data[i / 4][i % 4] = temperArr[i];
        }
    }


    //初始化图片
    private void initImage() {     //**先加载的图片在上
        //清空已出现的所有图片：用于改变位置
        this.getContentPane().removeAll();

        //显示胜利图标
        if(victory()){
          //  JLabel winj = new JLabel(new ImageIcon("pic/victory.jpg"));
            JLabel winj = new JLabel(new ImageIcon(GameJFrame.class.getResource("/pic/victory.jpg")));

            winj.setBounds(203,283,197,73);
            this.getContentPane().add(winj);
        }

        //显示步数
        JLabel s = new JLabel("步数:"+step);
        s.setBounds(50,30,100,20);
        this.getContentPane().add(s);


        //外循环：执行4次内循环
        for (int i = 0; i < 4; i++) {
            //内循环添加一行中的图片
            for (int j = 0; j < 4; j++) {
                int number = data[i][j];
                //创建一个图片ImageIcon的对象
               // ImageIcon icon = new ImageIcon("pic\\" + number + ".jpg");
               /* String p = "/pic/" + number + ".jpg";
                System.out.println("try load: " + p);
                System.out.println("url = " + GameJFrame.class.getResource(p)); */
                ImageIcon icon = new ImageIcon(GameJFrame.class.getResource("/pic/" + number + ".jpg"));

                //创建一个JLabel的对象（图像所放入的管理容器）
                JLabel jLabel = new JLabel(icon);
                //指定图片位置（左上角为原点）
                jLabel.setBounds(105 * j + 83, 105 * i + 134, 105, 105);
                //给图片添加边框
                jLabel.setBorder(new BevelBorder(BevelBorder.RAISED));//也可写0、1.0代表图片凸起来，1表示凹下去
                //getContentPane()用于获取隐藏的容器
                this.getContentPane().add(jLabel);
            }
        }

        //创建美化背景图片
        ImageIcon background = new ImageIcon(GameJFrame.class.getResource("/pic/background.jpg"));
        JLabel back = new JLabel(background);
        back.setBounds(40, 40, 508, 560);
        this.getContentPane().add(back); //用this

        //清空，初始化后的 刷新界面
        this.getContentPane().repaint();
    }


    private void initJMenuBar() {
        //创建整个java中的菜单对象
        JMenuBar jMenuBar = new JMenuBar();

        //创建菜单上的两个选项的对象（功能 关于我们）
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        //将每一个选项下面的条目添加到选项中
        functionJMenu.add(replayItem);
        functionJMenu.add(reloginItem);
        functionJMenu.add(closeItem);

        aboutJMenu.add(accountItem);

        //给条目绑定事件
        replayItem.addActionListener(this);
        reloginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem .addActionListener(this);

        //将菜单里的两个选项添加到菜单当中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //放置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        this.setSize(603, 680);
        this.setTitle("拼图单机版 v1.0");
        //设置页面置于图层最上方（不会被别的软件盖住）
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式(Ctrl+B看源码，3代表一种关闭模式）
        //也可替代为 this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        this.setDefaultCloseOperation(3);

        //取消图片icon默认的居中放置，只有取消了才会按照xy轴的形式添加组件
        this.setLayout(null);
        //给整个界面添加键盘键监听事件
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override  //按下不松手时，会调用到这个方法
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65) {
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(GameJFrame.class.getResource("/pic/All.jpg")));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            //创建美化背景图片
            ImageIcon background = new ImageIcon(GameJFrame.class.getResource("/pic/background.jpg"));
            JLabel back = new JLabel(background);
            back.setBounds(40, 40, 508, 560);
            this.getContentPane().add(back); //用this

            //刷新界面
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) { //键盘抬起来时移动
        //判断游戏是否胜利，如果胜利，此方法需要直接结束（return）。
        if(victory()){
            return; //1.返回结果。2.结束方法
        }

        int code = e.getKeyCode();
        if (code == 37) {
            System.out.println("向左移动");
            if (y == 3) {
                return; //越界判断
            }
            data[x][y] = data[x][y + 1];
            data[x][y + 1] = 0;
            y++;
            //增加步数
            step++;
            initImage(); //改变数组后重新初始化图片
        }
        if (code == 38) {
            System.out.println("向上移动");
            if (x == 3) {
                return; //越界判断
            }
            data[x][y] = data[x + 1][y];
            data[x + 1][y] = 0;
            x++;
            step++;
            initImage(); //改变数组后重新初始化图片
        }
        if (code == 39) {
            System.out.println("向右移动");
            if (y == 0) {
                return; //越界判断
            }
            data[x][y] = data[x][y - 1];
            data[x][y - 1] = 0;
            y--;
            step++;
            initImage(); //改变数组后重新初始化图片
        }
        if (code == 40) {
            System.out.println("向下移动");
            if (x == 0) {
                return; //越界判断
            }
            data[x][y] = data[x - 1][y];
            data[x - 1][y] = 0;
            x--;
            step++;
            initImage(); //改变数组后重新初始化图片
        } else if (code == 65) {  //显示原图a
            initImage();
        } else if (code == 87) {   //作弊码，直接胜利w
            data = new int[][]{
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0}
            };
            initImage();
        }
    }

    public boolean victory() {  //判断data数据是否和win中相同，判断是否胜利
          for(int i = 0;i< data.length;i++){
              for(int j = 0;j<data[i].length;j++){
                  if(data[i][j]!=win[i][j]){
                      return false;
                  }
              }
          }
          return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         Object obj = e.getSource(); //获取当前被点击的条目对象
         //判断
        if(obj == replayItem){
            System.out.println("重新游戏");
            step=0;
            initData();
            initImage();

        }else if(obj == reloginItem){
            this.setVisible(false);
            new LoginJFrame();
        }else if(obj == closeItem){
            System.exit(0);
        }else if(obj == accountItem){
            JDialog dialog = new JDialog(); //创建一个弹框对象
            JLabel J = new JLabel(new ImageIcon(GameJFrame.class.getResource("pic/tz.jpg")));
            J.setBounds(0,0,509,543);
            dialog.getContentPane().add(J);
            dialog.setSize(600,600);
            dialog.setAlwaysOnTop(true);
            dialog.setLocationRelativeTo(null);
            //不关闭则无法操作下面的界面
            dialog.setModal(true);
            dialog.setVisible(true);
            this.getContentPane().add(dialog);

        }
    }
}

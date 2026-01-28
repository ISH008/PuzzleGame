package Try;

import java.util.Random;

public class random2 {
    public static void main(String[] args) {
        //把一个一维数组中的数据打乱（0-15）
        // 添加到4个一组的二维数组。

        //1.定义一个一维数组
        int [] temperArr = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};

        //遍历数组，得到每一个元素，拿着每一个元素跟随机索引上的数据进行交换
        Random r= new Random();
        for(int i = 0;i< temperArr.length;i++){
            int index = r.nextInt(temperArr.length);
            //用遍历到的每个数据跟随机索引上的数据进行交换
            int temp = temperArr[i];
            temperArr[i] = temperArr[index];
            temperArr[index] = temp;
        }

        //遍历数组
        for(int i =0;i< temperArr.length;i++){
            System.out.print(temperArr[i]+" ");
        }

        System.out.println("下面是二维数组:");

        //添加到二维数组中
        int[][] data = new int[4][4];

        //解法二
        int index = 0;
        for(int i = 0;i< data.length;i++){
            for(int j = 0;j<data[i].length;j++){
                data[i][j] = temperArr[index];
                System.out.print(data[i][j]+" ");
                index++;
            }
            System.out.println();
        }

    }
}

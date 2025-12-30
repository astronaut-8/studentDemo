package adminEnd.register.utils;

import java.util.Random;

public class newRandNum {
    public static int  newRandNum() {
        // 创建一个Random对象
        Random random = new Random();

        // 生成一个随机整数
        int randomInt = random.nextInt(99999998)+1;

        return randomInt;
    }
}

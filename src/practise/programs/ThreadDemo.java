package practise.programs;

import java.util.Arrays;

public class ThreadDemo {
    int x = 10;
    public static void main(String[] args) {
        System.out.println("ThreadDemo.main");
        System.out.println("args = " + Arrays.toString(args));

        Thread t1=new Thread();
        t1.start();
        System.out.println("t1:"+t1.toString());
    }


}

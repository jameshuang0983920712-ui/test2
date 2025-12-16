

import java.util.ArrayList;
import java.util.Scanner;

public class Demo6 {
    public static void main(String[] args) {
        System.out.println("1. ArrayList 基本操作:\n");
        
        // 創建 ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        
        // 添加元素
        fruits.add("蘋果");
        fruits.add("香蕉");
        fruits.add("橘子");
        fruits.add("葡萄");
        System.out.println("初始水果列表: " + fruits);
        
        // 在指定位置插入
        fruits.add(2, "草莓");
        System.out.println("插入草莓後: " + fruits);
    }
}

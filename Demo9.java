public class Demo9 {
    public static void main(String[] args) {
        for (int i = 1; i < 10; i++) {
            if (i == 5) {
                break;  // 當 i = 5 時跳出迴圈
            }
            System.out.printf("i = %d%n", i);
        }
    }
}

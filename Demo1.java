import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = scanner.nextInt();
        // test-case : 99 , 97 , 92 , 93
        switch (score) {
            case 90:
                System.out.println("甲");
                break;
            case 80:
                System.out.println("乙");
                break;
            case 70:
                System.out.println("丙");
                break;
            case 60:
                System.out.println("丁");
                break;
            default:
                System.out.println("不及格");
                break;
        }
    }
}

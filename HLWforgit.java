
import java.util.Scanner;

public class HLWforgit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please key your name：");

        String name=scanner.next();

        System.out.println("Go fuck yourself "+ name);

        scanner.close();

    }
}

echo "# test2" >> README.md
git init
git add README.md
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/jameshuang0983920712-ui/test2.git
git push -u origin main


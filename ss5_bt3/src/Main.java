import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String inputString = sc.nextLine();


        String replacedString = inputString.replaceAll("[0-9]", "*");

        System.out.println("Chuỗi sau khi thay thế: " + replacedString);

        sc.close();
    }
}
import java.util.Scanner;

public class Calculator {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Введите два числа: ");
        int num1 = getInt();
        int num2 = getInt();
        char operation = getOperation();
        int result = calc(num1,num2,operation);
        System.out.println("Результат: " + result);
    }
    public static int getInt() {
        int num = 0;
        if(scan.hasNextInt()) {
            num = scan.nextInt();

        } else {
            System.out.println("Допущена ошибка при вводе");
            scan.next();
            num=getInt();
        }
        return num;
    }
    public static char getOperation() {
        System.out.println("Введите операцию(символом)");
        char operation;
        if(scan.hasNext()) {
            operation = scan.next().charAt(0);
        } else  {
            System.out.println("Введите операцию(символом)");
            scan.next();
            operation = getOperation();
        }
        return operation;
    }
    public static int calc(int num1, int num2, char operation) {
        int result;
        switch (operation) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                result = num1 / num2;
                break;


            default:
                System.out.println("Неверный ввод");
                result = calc(num1, num2, getOperation());
        }
        return result;
    }
}

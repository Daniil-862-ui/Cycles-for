//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача 1
        System.out.println("Задача 1:");
        int i;
        for (i = 0; i <= 10; i++) {
            System.out.println("Итерация цикла: " + i);
        }

        //Задача 2
        System.out.println("____________");
        System.out.println("Задача 2:");
        for (i = 10; i > 0; i--) {
            System.out.println("Итерация цикла: " + i);
        }

        //Задача 3
        System.out.println("____________");
        System.out.println("Задача 3:");
        for (i = 0; i <= 17; i++) {
            if (i % 2 == 0) {
                System.out.println("Итерация цикла: " + i);
            }
        }

        //Задача 4
        System.out.println("____________");
        System.out.println("Задача 4:");
        for (i = 10; i >= -10; i--) {
            System.out.println("Итерация цикла: " + i);
        }

        //Задача 5
        System.out.println("____________");
        System.out.println("Задача 5:");
        for (i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }

        //Задача 6
        System.out.println("____________");
        System.out.println("Задача 6:");
        for (i = 0; i < 99; i = i + 7) {
            if (i != 0) {
                System.out.println(i);
            }
        }

        //Задача 7
        System.out.println("____________");
        System.out.println("Задача 7:");
        for (i = 1; i < 1024; i *= 2) {
            System.out.println(i);
        }
        //Задача 8
        System.out.println("____________");
        System.out.println("Задача 8:");
        int month;
        double savings;
        double monthlyDeposits = 29000;
        for (month = 0, savings = 0; month <= 12; month++, savings += monthlyDeposits) {
            System.out.println("Месяц " + month + ", сумма накоплений равна " + Math.round(savings) + " рублей");
        }

        //Задача 9
        System.out.println("____________");
        System.out.println("Задача 9:");
        double annualInterest = 0.12;
        for (month = 0, savings = 0; month <= 12; month++, savings += monthlyDeposits + (savings * (Math.pow(1 + annualInterest, 1.0 / 12) - 1))) {
            System.out.println("Месяц " + month + ", сумма накоплений равна " + Math.round(savings) + " рублей");
        }

        //Задача 10
        int multiplicationResult;
        int multiplicationTwo = 2;
        for (i = 1, multiplicationResult = 1; i <= 10; i++, multiplicationResult = i * multiplicationTwo) {
            System.out.println("2*" + i + "=" + multiplicationResult);
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите строку:");
        String input = scanner.nextLine();

        //Содержит ли строка "Java"
        boolean containsJava = input.contains("Java");

        // Начинается ли строка с "I like"
        boolean startsWithILike = input.startsWith("I like");

        // Заканчивается ли строка на "!!!"
        boolean endsWithExclam = input.endsWith("!!!");

        // 4. Если все условия верны повышение регистра
        if (containsJava && startsWithILike && endsWithExclam) {
            System.out.println(input.toUpperCase());

            //Замена всех 'а' на 'о'
            String replaced = input.replace('a', 'o');

            // (символы с 7 по 10)
            String substring = replaced.substring(7, 11);

            System.out.println(substring);
        }

        scanner.close();
    }
}
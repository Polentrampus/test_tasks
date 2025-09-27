import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("ВИСЕЛИЦА" +
                "\nИгра началась, у вас осталось 6 жизней");
        HangmanGame game = new HangmanGame();

        Random random = new Random();
        String randomWord = Words.values()[random.nextInt(Words.values().length)].getDescription();
        Scanner scanner = new Scanner(System.in);
        StringBuilder currentWord = new StringBuilder();
        for (int i = 0; i < randomWord.length(); i++) {
            currentWord.append('_');
        }
        int errorNumber = 0;
        game.printNext();
        do {
            String input = null;
            while (true) {
                System.out.print("Введите русские буквы: ");

                if (scanner.hasNext("[а-яА-ЯёЁ]")) {
                    input = scanner.next();
                    break;
                } else {
                    String wrongInput = scanner.next();
                    System.out.println("Недопустимый ввод: '" + wrongInput + "'. " +
                            "Используйте только русские буквы.");
                }
            }

            boolean check = false;
            for (int i = 0; i < randomWord.length(); i++) {
                if (input.charAt(0) == Character.toLowerCase(randomWord.charAt(i))) {
                    currentWord.setCharAt(i, randomWord.charAt(i));
                    check = true;
                }
            }
            System.out.println(currentWord.toString());
            if (!check) {
                game.printNext();
                errorNumber++;
            }
            if (errorNumber >= 6) {
                System.out.println("Игра окончена");
                break;
            }
            System.out.printf("У вас осталось %d жизней\n", 6 - errorNumber);
        } while (!randomWord.contentEquals(currentWord));

        if (errorNumber < 6) {
            System.out.println("Ура! Вы победили!");
        }
    }
}
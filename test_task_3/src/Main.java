import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {

        GeneratorPassword generatorPassword = new GeneratorPassword();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Введите длину пароля: ");
        int capacityPassword;
        while (true) {
            try {
                capacityPassword = Integer.parseInt(reader.readLine());
                if (capacityPassword >= 8 && capacityPassword <= 12) {
                    break;
                } else {
                    System.out.println("Длина должна быть от 8 до 12! Попробуйте снова:");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите число:");
            }
        }

        String password = generatorPassword.generator(capacityPassword);
        System.out.println("Вот ваш пароль: " + password);

    }
}
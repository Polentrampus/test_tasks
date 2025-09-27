import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Список стран: ");
        for (UsdRates rates: UsdRates.values()){
            System.out.println(rates);
        }
        System.out.println("Выберите код страны, чью валюту вы хотите конвертировать: ");
        Scanner scanner = new Scanner(System.in);
        String selectedCountry;
        while(true){
            selectedCountry = scanner.next().toUpperCase();
            try {
                UsdRates.valueOf(selectedCountry);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка! Допустимые значения: " +
                        Arrays.toString(UsdRates.values()));
                System.out.print("Попробуйте снова: ");
            }
        }

        double money = -1;
        while (!(money > 0)) {
            System.out.print("Введите сумму в " + selectedCountry + " : ");
            while (!scanner.hasNext()) {
                System.out.println("Введите сумму в " + selectedCountry + " : ");
                scanner.next();
            }
            money = scanner.nextInt();
        }

        for (UsdRates rates: UsdRates.values()){
            System.out.println(String.format("%.2f",money) + " " + selectedCountry + " = "
                    + String.format("%.2f", СourseСonvector.converter(UsdRates.valueOf(selectedCountry), rates, money))
                    + " " + rates);
        }
    }
}
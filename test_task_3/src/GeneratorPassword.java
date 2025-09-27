import java.security.SecureRandom;
import java.util.Random;

public class GeneratorPassword {
    public String generator(int capacityPassword) {
        StringBuilder stringBuilder = new StringBuilder();

        StringBuilder capitalLetter = new StringBuilder();      //большая буква
        StringBuilder capitalLow = new StringBuilder();         //маленькая буква
        StringBuilder specialCharacters = new StringBuilder();
        StringBuilder numbers = new StringBuilder();

        char[] unusedСharacters = {'\"', '\'', '`', '\\', '<', '>', '|'};

        for (char i = 33; i <= 126; i++) {
            boolean isForbidden = false;
            for (char ch : unusedСharacters) {
                if (i == ch) {
                    isForbidden = true;
                    break;
                }
            }

            if (!isForbidden) {
                stringBuilder.append(i);

                if ((i >= 33 && i <= 47) ||
                        (i >= 58 && i <= 64) ||
                        (i >= 91 && i <= 96) ||
                        (i >= 123 && i <= 126)) {
                    specialCharacters.append(i);
                } else if (i >= 48 && i <= 57) {
                    numbers.append(i);
                } else if (i >= 97 && i <= 122) {
                    capitalLow.append(i);
                } else if (i >= 65 && i <= 90) {
                    capitalLetter.append(i);
                }
            }
        }
        String mask = stringBuilder.toString();

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();

        password.append(capitalLow.charAt(random.nextInt(capitalLow.length())));
        password.append(capitalLetter.charAt(random.nextInt(capitalLetter.length())));
        password.append(numbers.charAt(random.nextInt(numbers.length())));
        password.append(specialCharacters.charAt(random.nextInt(specialCharacters.length())));

        while (password.length() < capacityPassword) {
            int randomIndex = random.nextInt(mask.length());
            password.append(mask.charAt(randomIndex));
        }

        StringBuilder currentPassword = new StringBuilder();
        int length = password.length();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(password.length());
            currentPassword.append(password.charAt(index));
            password.deleteCharAt(index);
        }

        return currentPassword.toString();
    }
}

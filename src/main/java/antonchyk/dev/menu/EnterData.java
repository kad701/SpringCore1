package antonchyk.dev.menu;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Scanner;

@Component
public class EnterData {
    Scanner scanner = new Scanner(System.in);

    public String inputUserLogin() {
        System.out.println("Введите имя нового пользователя");
        return scanner.nextLine();
    }

    public String inputUserPassword() {
        System.out.println("Введите пароль нового пользователя");
        return scanner.nextLine();
    }

    public BigDecimal inputInitialMoneyAmount() {
        while (true) {
            try {
                System.out.println("Введите сумму внесенную новым пользователем");
                return new BigDecimal(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число корректно (например 1500.50)");
            }
        }
    }

    public int inputUserId() {
        System.out.println("Введите ID пользователя");
        int id = scanner.nextInt();
        scanner.nextLine();
        return id;
    }

    public int inputAccountId() {
        System.out.println("Введите номер аккаунта");
        int acc = scanner.nextInt();
        scanner.nextLine();
        return acc;
    }
}

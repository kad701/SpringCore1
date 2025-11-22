package antonchyk.dev.menu;

import antonchyk.dev.model.Account;
import antonchyk.dev.service.AccountService;
import antonchyk.dev.service.UserService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

@Component
public class OperationConsoleListener {

    private final UserService userService;
    private final AccountService accountService;
    private final Scanner scanner = new Scanner(System.in);

    private final EnterData eD;

    public OperationConsoleListener(UserService us, AccountService as, EnterData ed) {
        this.userService = us;
        this.accountService = as;
        this.eD = ed;
    }

    public void runMenu() {
        EnterData eD = new EnterData();
        while (true) {
            System.out.println("\n=== Меню операций ===");
            System.out.println("1. Создать пользователя");
            System.out.println("2. Показать всех пользователей");
            System.out.println("3. Удалить пользователя и его счета");
            System.out.println("4. Показать список счетов пользователя");
            System.out.println("5. Найти пользователя по ID");
            System.out.println("6. Создание нового аккаунта");
            System.out.println("7. Пополнение счета");
            System.out.println("8. Снятие со счета");
            System.out.println("9. Перевод между счетами");
            System.out.println("10. Закрытие счета");
            System.out.println("11. Поиск аккаунта");
            System.out.println("12. Получение всех аккаунтов пользователя");
            System.out.println("0. Выйти");
            System.out.print("Выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 ->
                        userService.addNewUser(eD.inputUserLogin(), eD.inputUserPassword(), eD.inputInitialMoneyAmount());
                case 2 -> userService.getAllUsers().forEach(System.out::println);
                case 3 -> userService.deleteUser(eD.inputUserId());
                case 4 -> {
                    List<Account> accs = userService.getAccountsByUserId(eD.inputUserId());
                    if (accs.isEmpty()) System.out.println("Нет аккаунтов");
                    else accs.forEach(System.out::println);
                }
                case 5 -> {
                    var u = userService.findUserById(eD.inputUserId());
                    System.out.println(u != null ? u : "Пользователь не найден");
                }
                case 6 -> accountService.createAccount(eD.inputUserId(), eD.inputInitialMoneyAmount());
                case 7 -> accountService.deposit(eD.inputAccountId(), eD.inputInitialMoneyAmount());
                case 8 -> accountService.withdraw(eD.inputAccountId(), eD.inputInitialMoneyAmount());
                case 9 ->
                        accountService.transfer(eD.inputAccountId(), eD.inputAccountId(), eD.inputInitialMoneyAmount());
                case 10 -> accountService.closeAccount(eD.inputAccountId());
                case 11 -> {
                    Account account = accountService.findAccountById(eD.inputAccountId());
                    System.out.println(account != null ? account : "Аккаунт не найден");
                }
                case 12 -> {
                    List<Account> accountsList = accountService.getAccountsForUser(eD.inputUserId());
                    if (accountsList.isEmpty()) System.out.println("Нет аккаунтов");
                    else accountsList.forEach(System.out::println);
                }
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }
}

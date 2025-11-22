package antonchyk.dev.service;

import antonchyk.dev.initialization.Initialization;
import antonchyk.dev.model.Account;
import antonchyk.dev.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final Initialization initialization;
    @Value("${account.transfer-commission}")
    private BigDecimal transferFeePercent;

    public AccountService(Initialization initialization) {
        this.initialization = initialization;
    }

    public void createAccount(int userId, BigDecimal initialAmount) {
        User user = initialization.getUsers().stream()
                .filter(u -> u.getIdUser() == userId)
                .findFirst()
                .orElse(null);

        if (user == null) {
            System.out.println("Пользователь не найден");
            return;
        }

        int newAccountId = initialization.getAccounts().stream()
                .mapToInt(Account::getIdAccount)
                .max()
                .orElse(0) + 1;

        Account account = new Account(newAccountId, userId, initialAmount);
        initialization.getAccounts().add(account);
        user.getAccounts().add(account);

        System.out.println("Аккаунт создан: " + account);
    }

    public void deposit(int accountId, BigDecimal amount) {
        Account acc = findAccountById(accountId);
        if (acc != null) {
            acc.setMoneyAmount(acc.getMoneyAmount().add(amount));
            System.out.println("Пополнение успешно. Баланс: " + acc.getMoneyAmount());
        } else {
            System.out.println("Аккаунт не найден");
        }
    }

    public void withdraw(int accountId, BigDecimal amount) {
        Account acc = findAccountById(accountId);
        if (acc != null) {
            if (acc.getMoneyAmount().compareTo(amount) >= 0) {
                acc.setMoneyAmount(acc.getMoneyAmount().subtract(amount));
                System.out.println("Снятие успешно. Баланс: " + acc.getMoneyAmount());
            } else {
                System.out.println("Недостаточно средств");
            }
        } else {
            System.out.println("Аккаунт не найден");
        }
    }

    public void transfer(int fromAccountId, int toAccountId, BigDecimal amount) {
        Account from = findAccountById(fromAccountId);
        Account to = findAccountById(toAccountId);

        if (from == null || to == null) {
            System.out.println("Аккаунт не найден");
            return;
        }

        BigDecimal fee = amount.multiply(transferFeePercent).divide(BigDecimal.valueOf(100));
        BigDecimal total = amount.add(fee);

        if (from.getMoneyAmount().compareTo(total) < 0) {
            System.out.println("Недостаточно средств для перевода");
            return;
        }

        from.setMoneyAmount(from.getMoneyAmount().subtract(total));
        to.setMoneyAmount(to.getMoneyAmount().add(amount));

        System.out.println("Перевод выполнен: " + amount + ", комиссия: " + fee);
    }

    public void closeAccount(int accountId) {
        Account account = findAccountById(accountId);
        if (account != null) {
            initialization.getAccounts().remove(account);
            User user = initialization.getUsers().stream()
                    .filter(u -> u.getIdUser() == account.getIdUser())
                    .findFirst().orElse(null);
            if (user != null) {
                user.getAccounts().remove(account);
            }
            System.out.println("Аккаунт закрыт");
        } else {
            System.out.println("Аккаунт не найден");
        }
    }

    public Account findAccountById(int accountId) {
        return initialization.getAccounts().stream()
                .filter(a -> a.getIdAccount() == accountId)
                .findFirst()
                .orElse(null);
    }

    public List<Account> getAccountsForUser(int userId) {
        return initialization.getAccounts().stream()
                .filter(a -> a.getIdUser() == userId)
                .toList();
    }
}

package antonchyk.dev.initialization;

import antonchyk.dev.model.Account;
import antonchyk.dev.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class Initialization {

    private final List<User> users = new ArrayList<>();
    private final List<Account> accounts = new ArrayList<>();
    @Value("${account.default-amount}")
    private BigDecimal defaultAmount;

    @PostConstruct
    public void init() {
        createInitialAccountList();
        createInitialUsersList();
        System.out.println("Инициализация завершена!");
    }

    public List<Account> createInitialAccountList() {
        accounts.add(new Account(1, 1, BigDecimal.valueOf(1000)));
        accounts.add(new Account(2, 2, BigDecimal.valueOf(1500)));
        accounts.add(new Account(3, 3, BigDecimal.valueOf(1200)));
        accounts.add(new Account(4, 4, BigDecimal.valueOf(1300)));
        accounts.add(new Account(5, 5, BigDecimal.valueOf(1100)));
        accounts.add(new Account(6, 6, BigDecimal.valueOf(900)));
        accounts.add(new Account(7, 1, BigDecimal.valueOf(1300)));
        return accounts;
    }

    public List<User> createInitialUsersList() {
        users.add(new User(1, "bob", "bobP", getAccountsForUser(1)));
        users.add(new User(2, "alice", "aliceP", getAccountsForUser(2)));
        users.add(new User(3, "mike", "mikeP", getAccountsForUser(3)));
        users.add(new User(4, "kate", "kateP", getAccountsForUser(4)));
        users.add(new User(5, "john", "johnP", getAccountsForUser(5)));
        users.add(new User(6, "sam", "samP", getAccountsForUser(6)));
        return users;
    }

    private List<Account> getAccountsForUser(int userId) {
        return accounts.stream()
                .filter(acc -> acc.getIdUser() == userId)
                .collect(Collectors.toList());
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}

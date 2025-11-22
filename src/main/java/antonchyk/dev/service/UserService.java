package antonchyk.dev.service;

import antonchyk.dev.initialization.Initialization;
import antonchyk.dev.model.Account;
import antonchyk.dev.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final Initialization initialization;

    public UserService(Initialization initialization) {
        this.initialization = initialization;
    }

    public List<User> getAllUsers() {
        return initialization.getUsers();
    }

    public User findUserById(int idUser) {
        return initialization.getUsers().stream()
                .filter(u -> u.getIdUser() == idUser)
                .findFirst()
                .orElse(null);
    }

    public void addNewUser(String login, String password, BigDecimal initialAmount) {
        boolean exists = initialization.getUsers().stream()
                .anyMatch(u -> u.getLogin().equals(login));
        if (exists) {
            System.out.println("Пользователь с таким логином уже существует");
            return;
        }

        int newUserId = initialization.getUsers().stream()
                .mapToInt(User::getIdUser)
                .max()
                .orElse(0) + 1;

        int newAccountId = initialization.getAccounts().stream()
                .mapToInt(Account::getIdAccount)
                .max()
                .orElse(0) + 1;

        Account newAccount = new Account(newAccountId, newUserId, initialAmount);
        initialization.getAccounts().add(newAccount);

        List<Account> userAccounts = new ArrayList<>();
        userAccounts.add(newAccount);

        initialization.getUsers().add(new User(newUserId, login, password, userAccounts));

        System.out.println("Новый пользователь создан. ID: " + newUserId);
    }

    public void deleteUser(int idUser) {
        User user = findUserById(idUser);
        if (user != null) {
            initialization.getUsers().remove(user);
            initialization.getAccounts().removeAll(user.getAccounts());
            System.out.println("Пользователь удалён");
        } else {
            System.out.println("Пользователь не найден");
        }
    }

    public List<Account> getAccountsByUserId(int idUser) {
        User user = findUserById(idUser);
        if (user != null) {
            return user.getAccounts();
        }
        return new ArrayList<>();
    }
}

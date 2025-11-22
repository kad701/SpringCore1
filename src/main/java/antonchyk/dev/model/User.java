package antonchyk.dev.model;

import java.util.List;

public class User {
    private int idUser;
    private String login;
    private String pasword;
    private List<Account> accounts;

    @Override
    public String toString() {
        List<Integer> accountIds = accounts == null
                ? List.of()
                : accounts.stream()
                .map(Account::getIdAccount)
                .toList();

        return String.format(
                "User ID: %d | Login: %-10s | Accounts: %s",
                idUser, login, accountIds
        );
    }


    public User(int idUser, String login, String pasword, List<Account> accounts) {
        this.idUser = idUser;
        this.login = login;
        this.pasword = pasword;
        this.accounts = accounts;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

}

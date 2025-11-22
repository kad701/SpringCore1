package antonchyk.dev.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Account {
    private int idAccount;
    private int idUser;
    private BigDecimal moneyAmount;

    public Account(int idAccount, int idUser, BigDecimal moneyAmount) {
        this.idAccount = idAccount;
        this.idUser = idUser;
        this.moneyAmount = moneyAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return idAccount == account.idAccount && idUser == account.idUser;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAccount, idUser);
    }

    @Override
    public String toString() {
        return "Account{" +
                "idAccount=" + idAccount +
                ", idUser=" + idUser +
                ", moneyAmount=" + moneyAmount +
                '}';
    }

    public int getIdAccount() {
        return idAccount;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public BigDecimal getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(BigDecimal moneyAmount) {
        this.moneyAmount = moneyAmount;
    }
}

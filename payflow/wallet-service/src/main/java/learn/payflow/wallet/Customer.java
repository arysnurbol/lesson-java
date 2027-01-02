package learn.payflow.wallet;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    private Long id;
    private String name;

    @OneToMany
    @JoinColumn(name = "customer_id")
    private List<Wallet> wallets;

    protected Customer() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Wallet> getWallets() {
        return wallets;
    }
}
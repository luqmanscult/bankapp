package com.bankapp.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {
    private int id;
    private Integer accountFrom;
    private Integer accountTo;
    private BigDecimal amount;
    private String description;
    private Timestamp createdAt;

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Integer getAccountFrom() { return accountFrom; }
    public void setAccountFrom(Integer accountFrom) { this.accountFrom = accountFrom; }
    public Integer getAccountTo() { return accountTo; }
    public void setAccountTo(Integer accountTo) { this.accountTo = accountTo; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}

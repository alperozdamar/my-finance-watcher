package com.alper.finance.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "household_setting")
public class HouseholdSetting {

    public static final int SINGLETON_ID = 1;
    public static final int DEFAULT_MORTGAGE_PAYMENT = 2991;

    @Id
    private int id;

    @Column(name = "monthly_mortgage_payment")
    private int monthlyMortgagePayment;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMonthlyMortgagePayment() {
        return monthlyMortgagePayment;
    }

    public void setMonthlyMortgagePayment(int monthlyMortgagePayment) {
        this.monthlyMortgagePayment = monthlyMortgagePayment;
    }
}

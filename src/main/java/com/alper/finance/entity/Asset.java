package com.alper.finance.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "asset")
public class Asset {

    // define fields

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "date")
    private Date date;

    @Column(name = "boa")
    private int boa;

    @Column(name = "chase")
    private int chase;

    @Column(name = "hsbc_tr")
    private int hsbcTr;

    @Column(name = "stock")
    private int stock;

    @Column(name = "ret_401k")
    private int ret401k;

    @Column(name = "ret_serda", columnDefinition = "int(11) default 0")
    private int retSerda;

    @Column(name = "serda", columnDefinition = "int(11) default 0") 
    private int serda;
    
    @Column(name = "debt", columnDefinition = "int(11) default 0")
    private int debt;
    
    private int difference;

    @Column(name = "total")
    private int total;

    @Column(name = "description")
    private String description;

    @Column(name = "available_rsu", columnDefinition = "int(11) default 0")
    private int availableRsu;

    @Column(name = "alp_529", columnDefinition = "int(11) default 0")
    private int alp529;
    
    
    @Transient
    private int moneyReady;

    // define constructors
    public Asset() {
    }

    public Asset(int id, Date date, int boa, int chase, int hsbcTr, int stock, int ret401k, int retSerda, int total) {
        this.id = id;
        this.date = date;
        this.boa = boa;
        this.chase = chase;
        this.hsbcTr = hsbcTr;
        this.stock = stock;
        this.ret401k = ret401k;
        this.retSerda = retSerda;
        this.total = total;
    }

    // define getter/setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public int getBoa() {
        return boa;
    }


    public void setBoa(int boa) {
        this.boa = boa;
    }


    public int getChase() {
        return chase;
    }


    public void setChase(int chase) {
        this.chase = chase;
    }


    public int getHsbcTr() {
        return hsbcTr;
    }


    public void setHsbcTr(int hsbcTr) {
        this.hsbcTr = hsbcTr;
    }


    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getRet401k() {
        return ret401k;
    }

    public void setRet401k(int ret401k) {
        this.ret401k = ret401k;
    }

    public int getRetSerda() {
        return retSerda;
    }

    public void setRetSerda(int retSerda) {
        this.retSerda = retSerda;
    }

    public int getDifference() {
        return difference;
    }

    public void setDifference(int difference) {
        this.difference = difference;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getSerda() { return serda; }

    public void setSerda(int serda) {
        this.serda = serda;
    }

    public int getDebt() { return debt; }

    public void setDebt(int debt) {        this.debt = debt; }

    public int getMoneyReady() {
        return boa + chase + hsbcTr + stock + serda - debt;
    }

    // Getter and Setter
    public int getAvailableRsu() {
        return availableRsu;
    }

    public void setAvailableRsu(int availableRsu) {
        this.availableRsu = availableRsu;
    }

    public int getAlp529() {
        return alp529;
    }

    public void setAlp529(int alp529) {
        this.alp529 = alp529;
    }

    @Override
    public String toString() {
        return "Asset{" +
                "id=" + id +
                ", date=" + date +
                ", boa=" + boa +
                ", chase=" + chase +
                ", hsbcTr=" + hsbcTr +
                ", stock=" + stock +
                ", ret401k=" + ret401k +
                ", retSerda=" + retSerda +
                ", serda=" + serda +
                ", debt=" + debt +
                ", availableRsu=" + availableRsu +
                ", alp529=" + alp529 +
                ", difference=" + difference +
                ", total=" + total +
                ", description='" + description + '\'' +
                '}';
    }
}












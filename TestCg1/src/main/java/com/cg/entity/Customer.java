package com.cg.entity;

import jakarta.persistence.*;

@Entity
@Table(name="abes_customerss")
public class Customer {

    @Id
    private int customer_id;

    @Column(nullable=false)
    private String customer_name;

    public Customer() {}

    public Customer(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
}
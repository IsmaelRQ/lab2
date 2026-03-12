package com.udea.view;

import com.udea.entity.Customer;

/**
 * Clase base abstracta para los ManagedBeans de la consulta bancaria.
 * Contiene las propiedades comunes: customerId, password y customer.
 */
public abstract class BankingBeanBase {

    protected String customerId, password;
    protected Customer customer;

    public String getCustomerId() {
        return (customerId);
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getPassword() {
        return (password);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Customer getCustomer() {
        return (customer);
    }

    public abstract String showBalance();
}

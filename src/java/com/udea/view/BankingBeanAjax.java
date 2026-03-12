package com.udea.view;

import com.udea.session.CustomerFacadeLocal;
import javax.ejb.EJB;

/**
 * ManagedBean para la consulta bancaria con Ajax.
 * Ejercicio 1: Consulta de saldo usando execute="@form" y render.
 * Registrado en faces-config.xml como managed-bean con scope session.
 */
public class BankingBeanAjax extends BankingBeanBase {

    @EJB
    private CustomerFacadeLocal customerFacade;

    public BankingBeanAjax() {
    }

    private String message = "";

    public String getMessage() {
        return (message);
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String showBalance() {
        if (!password.equals("secret")) {
            message = "Incorrect password";
        } else {
            customer = customerFacade.findById(customerId);

            if (customer == null) {
                message = "Unknown customer";
            } else {
                message = String.format("Balance for %s %s is $%,.2f",
                        customer.getFirstname(),
                        customer.getLastname(),
                        customer.getBalance());
            }
        }
        return (null);
    }
}

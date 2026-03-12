package com.udea.session;

import com.udea.entity.Customer;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * EJB Session Bean - Facade para la entidad Customer.
 * Ejercicio 1: Consulta Bancaria con Ajax.
 */
@Stateless
public class CustomerFacade extends AbstractFacade<Customer> implements CustomerFacadeLocal {

    @PersistenceContext(unitName = "BancoAjaxPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CustomerFacade() {
        super(Customer.class);
    }

    @Override
    public Customer findById(String id) {
        try {
            Query q = em.createNamedQuery("Customer.findById");
            q.setParameter("id", id);
            return (Customer) q.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}

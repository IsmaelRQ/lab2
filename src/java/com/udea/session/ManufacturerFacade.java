package com.udea.session;

import com.udea.entity.Manufacturer;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

/**
 * EJB Session Bean - Facade para la entidad Manufacturer.
 * Ejercicio 2: Búsqueda dinámica con Ajax y CriteriaBuilder.
 */
@Stateless
public class ManufacturerFacade extends AbstractFacade<Manufacturer> implements ManufacturerFacadeLocal {

    @PersistenceContext(unitName = "BancoAjaxPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ManufacturerFacade() {
        super(Manufacturer.class);
    }

    @Override
    public List<Manufacturer> findByName(String name) {
        String $name = "%" + name.replaceAll(" ", "%") + "%";

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Manufacturer> cq = cb.createQuery(Manufacturer.class);
        Root<Manufacturer> manufacturer = cq.from(Manufacturer.class);

        cq.select(manufacturer);
        cq.where(cb.like(
                manufacturer.get("name").as(String.class),
                $name));

        List<Manufacturer> list = em.createQuery(cq).getResultList();
        return list;
    }
}

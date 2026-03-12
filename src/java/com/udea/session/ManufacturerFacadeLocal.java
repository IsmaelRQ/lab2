package com.udea.session;

import com.udea.entity.Manufacturer;
import java.util.List;
import javax.ejb.Local;

/**
 * Interfaz local del EJB ManufacturerFacade.
 */
@Local
public interface ManufacturerFacadeLocal {

    void create(Manufacturer manufacturer);

    void edit(Manufacturer manufacturer);

    void remove(Manufacturer manufacturer);

    Manufacturer find(Object id);

    List<Manufacturer> findAll();

    List<Manufacturer> findRange(int[] range);

    int count();

    List<Manufacturer> findByName(String name);
}

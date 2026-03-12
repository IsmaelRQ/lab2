package com.udea.view;

import com.udea.entity.Manufacturer;
import com.udea.session.ManufacturerFacadeLocal;
import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.event.AjaxBehaviorEvent;

/**
 * ManagedBean para la búsqueda dinámica de fabricantes.
 * Ejercicio 2: Tabla dinámica con Ajax y CriteriaBuilder.
 */
@Named(value = "manufacturerManagedBean")
@SessionScoped
public class ManufacturerManagedBean implements Serializable {

    @EJB
    private ManufacturerFacadeLocal manufacturerFacade;

    /**
     * Creates a new instance of ManufacturerManagedBean
     */
    public ManufacturerManagedBean() {
    }

    private String nombre = "";

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private List<Manufacturer> manufacturerList;

    public List<Manufacturer> getManufacturerList() {
        return manufacturerList;
    }

    public void setManufacturerList(List<Manufacturer> manufacturerList) {
        this.manufacturerList = manufacturerList;
    }

    public List<Manufacturer> getListByName() {
        if (manufacturerList == null) {
            manufacturerList = manufacturerFacade.findByName(nombre);
        }
        return manufacturerList;
    }

    public void nombreChangeListener(AjaxBehaviorEvent event) {
        manufacturerList = manufacturerFacade.findByName(nombre);
    }
}

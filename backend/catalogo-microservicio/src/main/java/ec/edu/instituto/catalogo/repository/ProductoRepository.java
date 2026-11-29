/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.instituto.catalogo.repository;
import ec.edu.instituto.catalogo.modelo.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import jakarta.transaction.Transactional;


@ApplicationScoped
/**
 *
 * @author hp
 */
public class ProductoRepository {
   @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    // Consultar todos los productos
    public List<Producto> listar() {
        return em.createQuery(
                "SELECT p FROM Producto p",
                Producto.class
        ).getResultList();
    }
    
    // Guardar un producto nuevo
    @Transactional
    public Producto guardar(Producto producto) {
        em.persist(producto);
        return producto;
    }
    
    // Actualizar un producto existente
    @Transactional
    public Producto actualizar(Long id, Producto producto) {

        Producto existente = em.find(Producto.class, id);

        if (existente == null) {
            return null;
        }

        existente.setNombre(producto.getNombre());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());

        return em.merge(existente);
    }
    
    // Eliminar un producto
    @Transactional
    public boolean eliminar(Long id) {

        Producto producto = em.find(Producto.class, id);

        if (producto == null) {
            return false;
        }

        em.remove(producto);
        return true;
    }
}

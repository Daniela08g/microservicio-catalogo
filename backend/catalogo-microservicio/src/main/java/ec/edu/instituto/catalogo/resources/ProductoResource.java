/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.instituto.catalogo.resources;
import ec.edu.instituto.catalogo.modelo.Producto;
import ec.edu.instituto.catalogo.repository.ProductoRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.DELETE;

@Path("productos")
@RequestScoped
/**
 *
 * @author hp
 */
public class ProductoResource {
    @Inject
    private ProductoRepository productoRepository;

    // Consultar todos los productos
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Producto> listar() {
        return productoRepository.listar();
    }
    
    // Registrar un producto nuevo
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrar(Producto producto) {

        Producto nuevoProducto = productoRepository.guardar(producto);

        return Response
                .status(Response.Status.CREATED)
                .entity(nuevoProducto)
                .build();
    }
    
    // Actualizar un producto existente
    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") Long id, Producto producto) {

        System.out.println("ID recibido: " + id);
        System.out.println("Nombre recibido: " + producto.getNombre());
        System.out.println("Precio recibido: " + producto.getPrecio());
        System.out.println("Stock recibido: " + producto.getStock());

        Producto actualizado = productoRepository.actualizar(id, producto);

        if (actualizado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(actualizado).build();
    }
    
    // Eliminar un producto
    @DELETE
    @Path("{id}")
    public Response eliminar(@PathParam("id") Long id) {
        boolean eliminado = productoRepository.eliminar(id);

        if (!eliminado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();
    }
}

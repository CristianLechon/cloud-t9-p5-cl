package uce.edu.api.interfaces;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.api.application.ProductoService;
import uce.edu.api.application.representation.ProductoRepresentation;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    private ProductoService productoService;

    @GET
    public Response listarTodos(){
        var res = this.productoService.listarTodos();
        return Response.status(Response.Status.OK).entity(ApiResponse.of(res)).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return this.productoService.buscarPorId(id)
                .map(p -> Response.ok(ApiResponse.of(p)))
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(ApiResponse.of("Producto no encontrado con id: " + id)))
                .build();
    }

    @POST
    @Path("/")
    public Response crearProducto(ProductoRepresentation pr){
        this.productoService.crear(pr);
        return Response.status(Response.Status.CREATED).entity(ApiResponse.of(pr)).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, ProductoRepresentation pr) {
        return this.productoService.actualizar(id, pr)
                .map(p -> Response.ok(ApiResponse.of(p)))
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(ApiResponse.of("Producto no encontrado con id: " + id)))
                .build();
    }

    @PATCH
    @Path("/{id}")
    public Response actualizarParcial(@PathParam("id") Long id, ProductoRepresentation pr) {
        return this.productoService.actualizarParcial(id, pr)
                .map(p -> Response.ok(ApiResponse.of(p)))
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(ApiResponse.of("Producto no encontrado con id: " + id)))
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        return this.productoService.eliminar(id)
                .map(it -> Response.ok(ApiResponse.of("Producto eliminado con id: " + id)))
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(ApiResponse.of("Producto no encontrado con id: " + id)))
                .build();
    }
}

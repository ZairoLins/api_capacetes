package br.unitins.topicos1.resource;

import br.unitins.topicos1.dto.MarcaRequest;
import br.unitins.topicos1.dto.MarcaResponse;
import br.unitins.topicos1.service.MarcaService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/marcas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MarcaResource {

    @Inject
    MarcaService service;

    @GET
    public List<MarcaResponse> listAll() {
        return service.listAll();
    }

    @GET
    @Path("/{id}")
    public MarcaResponse findById(@PathParam("id") Long id) {
        return service.findResponseById(id);
    }

    @POST
    public Response create(@Valid MarcaRequest request) {
        MarcaResponse response = service.create(request);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    public MarcaResponse update(@PathParam("id") Long id, @Valid MarcaRequest request) {
        return service.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}

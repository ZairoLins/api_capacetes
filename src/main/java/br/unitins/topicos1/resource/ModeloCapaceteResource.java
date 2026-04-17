package br.unitins.topicos1.resource;

import br.unitins.topicos1.dto.ModeloCapaceteRequest;
import br.unitins.topicos1.dto.ModeloCapaceteResponse;
import br.unitins.topicos1.service.ModeloCapaceteService;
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

@Path("/modelos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModeloCapaceteResource {

    @Inject
    ModeloCapaceteService service;

    @GET
    public List<ModeloCapaceteResponse> listAll() {
        return service.listAll();
    }

    @GET
    @Path("/{id}")
    public ModeloCapaceteResponse findById(@PathParam("id") Long id) {
        return service.findResponseById(id);
    }

    @POST
    public Response create(@Valid ModeloCapaceteRequest request) {
        ModeloCapaceteResponse response = service.create(request);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    public ModeloCapaceteResponse update(@PathParam("id") Long id, @Valid ModeloCapaceteRequest request) {
        return service.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
}

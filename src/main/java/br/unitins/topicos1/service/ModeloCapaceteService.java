package br.unitins.topicos1.service;

import br.unitins.topicos1.dto.ModeloCapaceteRequest;
import br.unitins.topicos1.dto.ModeloCapaceteResponse;
import br.unitins.topicos1.entity.ModeloCapacete;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ModeloCapaceteService {

    public List<ModeloCapaceteResponse> listAll() {
        return ModeloCapacete.<ModeloCapacete>listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ModeloCapaceteResponse findResponseById(Long id) {
        return toResponse(findById(id));
    }

    public ModeloCapacete findById(Long id) {
        return ModeloCapacete.<ModeloCapacete>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Modelo de capacete não encontrado."));
    }

    @Transactional
    public ModeloCapaceteResponse create(ModeloCapaceteRequest request) {
        ModeloCapacete modelo = new ModeloCapacete();
        modelo.nome = request.nome;
        modelo.persist();
        return toResponse(modelo);
    }

    @Transactional
    public ModeloCapaceteResponse update(Long id, ModeloCapaceteRequest request) {
        ModeloCapacete modelo = findById(id);
        modelo.nome = request.nome;
        return toResponse(modelo);
    }

    @Transactional
    public void delete(Long id) {
        ModeloCapacete modelo = findById(id);
        modelo.delete();
    }

    public ModeloCapaceteResponse toResponse(ModeloCapacete modelo) {
        ModeloCapaceteResponse response = new ModeloCapaceteResponse();
        response.id = modelo.id;
        response.nome = modelo.nome;
        return response;
    }
}


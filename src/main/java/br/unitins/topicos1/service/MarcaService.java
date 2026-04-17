package br.unitins.topicos1.service;

import br.unitins.topicos1.dto.MarcaRequest;
import br.unitins.topicos1.dto.MarcaResponse;
import br.unitins.topicos1.entity.Marca;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class MarcaService {

    public List<MarcaResponse> listAll() {
        return Marca.<Marca>listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public MarcaResponse findResponseById(Long id) {
        return toResponse(findById(id));
    }

    public Marca findById(Long id) {
        return Marca.<Marca>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Marca não encontrada."));
    }

    @Transactional
    public MarcaResponse create(MarcaRequest request) {
        Marca marca = new Marca();
        marca.nome = request.nome;
        marca.paisOrigem = request.paisOrigem;
        marca.persist();
        return toResponse(marca);
    }

    @Transactional
    public MarcaResponse update(Long id, MarcaRequest request) {
        Marca marca = findById(id);
        marca.nome = request.nome;
        marca.paisOrigem = request.paisOrigem;
        return toResponse(marca);
    }

    @Transactional
    public void delete(Long id) {
        Marca marca = findById(id);
        marca.delete();
    }

    public MarcaResponse toResponse(Marca marca) {
        MarcaResponse response = new MarcaResponse();
        response.id = marca.id;
        response.nome = marca.nome;
        response.paisOrigem = marca.paisOrigem;
        return response;
    }
}

package br.unitins.topicos1.service;

import br.unitins.topicos1.dto.FornecedorRequest;
import br.unitins.topicos1.dto.FornecedorResponse;
import br.unitins.topicos1.entity.Fornecedor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class FornecedorService {

    public List<FornecedorResponse> listAll() {
        return Fornecedor.<Fornecedor>listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FornecedorResponse findResponseById(Long id) {
        return toResponse(findById(id));
    }

    public Fornecedor findById(Long id) {
        return Fornecedor.<Fornecedor>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Fornecedor não encontrado."));
    }

    @Transactional
    public FornecedorResponse create(FornecedorRequest request) {
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.nome = request.nome;
        fornecedor.cnpj = request.cnpj;
        fornecedor.email = request.email;
        fornecedor.persist();
        return toResponse(fornecedor);
    }

    @Transactional
    public FornecedorResponse update(Long id, FornecedorRequest request) {
        Fornecedor fornecedor = findById(id);
        fornecedor.nome = request.nome;
        fornecedor.cnpj = request.cnpj;
        fornecedor.email = request.email;
        return toResponse(fornecedor);
    }

    @Transactional
    public void delete(Long id) {
        Fornecedor fornecedor = findById(id);
        fornecedor.delete();
    }

    public FornecedorResponse toResponse(Fornecedor fornecedor) {
        FornecedorResponse response = new FornecedorResponse();
        response.id = fornecedor.id;
        response.nome = fornecedor.nome;
        response.cnpj = fornecedor.cnpj;
        response.email = fornecedor.email;
        return response;
    }
}

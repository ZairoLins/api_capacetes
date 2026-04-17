package br.unitins.topicos1.service;

import br.unitins.topicos1.dto.AtributoVariacaoRequest;
import br.unitins.topicos1.dto.AtributoVariacaoResponse;
import br.unitins.topicos1.dto.CapaceteRequest;
import br.unitins.topicos1.dto.CapaceteResponse;
import br.unitins.topicos1.dto.ImagemProdutoResponse;
import br.unitins.topicos1.dto.VariacaoCapaceteResponse;
import br.unitins.topicos1.entity.AtributoVariacao;
import br.unitins.topicos1.entity.Capacete;
import br.unitins.topicos1.entity.ImagemProduto;
import br.unitins.topicos1.entity.VariacaoCapacete;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CapaceteService {

    private final ModeloCapaceteService modeloService;
    private final MarcaService marcaService;
    private final FornecedorService fornecedorService;

    public CapaceteService(ModeloCapaceteService modeloService,
                           MarcaService marcaService,
                           FornecedorService fornecedorService) {
        this.modeloService = modeloService;
        this.marcaService = marcaService;
        this.fornecedorService = fornecedorService;
    }

    public List<CapaceteResponse> listAll() {
        return Capacete.<Capacete>listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public CapaceteResponse findResponseById(Long id) {
        return toResponse(findById(id));
    }

    public Capacete findById(Long id) {
        return Capacete.<Capacete>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Capacete não encontrado."));
    }

    @Transactional
    public CapaceteResponse create(CapaceteRequest request) {
        Capacete capacete = buildEntity(request);
        capacete.persist();
        return toResponse(capacete);
    }

    @Transactional
    public CapaceteResponse update(Long id, CapaceteRequest request) {
        Capacete capacete = findById(id);
        capacete.nome = request.nome;
        capacete.descricao = request.descricao;
        capacete.peso = request.peso;
        capacete.homologacaoInmetro = request.homologacaoInmetro;
        capacete.modalidade = request.modalidade;
        capacete.tipo = request.tipo;
        capacete.modelo = modeloService.findById(request.modeloId);
        capacete.marca = marcaService.findById(request.marcaId);
        capacete.fornecedor = fornecedorService.findById(request.fornecedorId);
        capacete.variacoes.clear();
        capacete.imagens.clear();
        request.variacoes.forEach(item -> {
            VariacaoCapacete variacao = buildVariacao(item);
            variacao.capacete = capacete;
            capacete.variacoes.add(variacao);
        });
        request.imagens.forEach(item -> {
            ImagemProduto imagem = new ImagemProduto();
            imagem.url = item.url;
            imagem.principal = item.principal;
            imagem.capacete = capacete;
            capacete.imagens.add(imagem);
        });
        return toResponse(capacete);
    }

    @Transactional
    public void delete(Long id) {
        Capacete capacete = findById(id);
        capacete.delete();
    }

    private Capacete buildEntity(CapaceteRequest request) {
        Capacete capacete = new Capacete();
        capacete.nome = request.nome;
        capacete.descricao = request.descricao;
        capacete.peso = request.peso;
        capacete.homologacaoInmetro = request.homologacaoInmetro;
        capacete.modalidade = request.modalidade;
        capacete.tipo = request.tipo;
        capacete.modelo = modeloService.findById(request.modeloId);
        capacete.marca = marcaService.findById(request.marcaId);
        capacete.fornecedor = fornecedorService.findById(request.fornecedorId);
        request.variacoes.forEach(item -> {
            VariacaoCapacete variacao = buildVariacao(item);
            variacao.capacete = capacete;
            capacete.variacoes.add(variacao);
        });
        request.imagens.forEach(item -> {
            ImagemProduto imagem = new ImagemProduto();
            imagem.url = item.url;
            imagem.principal = item.principal;
            imagem.capacete = capacete;
            capacete.imagens.add(imagem);
        });
        return capacete;
    }

    private VariacaoCapacete buildVariacao(br.unitins.topicos1.dto.VariacaoCapaceteRequest item) {
        VariacaoCapacete variacao = new VariacaoCapacete();
        variacao.sku = item.sku;
        variacao.preco = item.preco;
        variacao.estoque = item.estoque;
        variacao.atributoVariacao = buildAtributo(item.atributoVariacao);
        return variacao;
    }

    private AtributoVariacao buildAtributo(AtributoVariacaoRequest item) {
        AtributoVariacao atributo = new AtributoVariacao();
        atributo.tamanho = item.tamanho;
        atributo.cor = item.cor;
        atributo.tipoViseira = item.tipoViseira;
        return atributo;
    }

    private CapaceteResponse toResponse(Capacete capacete) {
        CapaceteResponse response = new CapaceteResponse();
        response.id = capacete.id;
        response.nome = capacete.nome;
        response.descricao = capacete.descricao;
        response.peso = capacete.peso;
        response.homologacaoInmetro = capacete.homologacaoInmetro;
        response.modalidade = capacete.modalidade;
        response.tipo = capacete.tipo;

        response.modelo = modeloService.toResponse(capacete.modelo);
        response.marca = marcaService.toResponse(capacete.marca);
        response.fornecedor = fornecedorService.toResponse(capacete.fornecedor);

        capacete.variacoes.forEach(item -> {
            VariacaoCapaceteResponse variacao = new VariacaoCapaceteResponse();
            variacao.id = item.id;
            variacao.sku = item.sku;
            variacao.preco = item.preco;
            variacao.estoque = item.estoque;
            variacao.atributoVariacao = toAtributoResponse(item.atributoVariacao);
            response.variacoes.add(variacao);
        });

        capacete.imagens.forEach(item -> {
            ImagemProdutoResponse imagem = new ImagemProdutoResponse();
            imagem.id = item.id;
            imagem.url = item.url;
            imagem.principal = item.principal;
            response.imagens.add(imagem);
        });

        return response;
    }

    private AtributoVariacaoResponse toAtributoResponse(AtributoVariacao atributo) {
        AtributoVariacaoResponse response = new AtributoVariacaoResponse();
        response.tamanho = atributo.tamanho;
        response.cor = atributo.cor;
        response.tipoViseira = atributo.tipoViseira;
        return response;
    }
}

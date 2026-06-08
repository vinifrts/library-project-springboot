package com.biblioteca.emprestimo.service;

import com.biblioteca.emprestimo.client.AcervoClient;
import com.biblioteca.emprestimo.client.UsuarioClient;
import com.biblioteca.emprestimo.dto.*;
import com.biblioteca.emprestimo.entity.Emprestimo;
import com.biblioteca.emprestimo.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmprestimoService {

    private final EmprestimoRepository repository;
    private final UsuarioClient usuarioClient;
    private final AcervoClient acervoClient;

    public EmprestimoService(EmprestimoRepository repository,
                              UsuarioClient usuarioClient,
                              AcervoClient acervoClient) {
        this.repository = repository;
        this.usuarioClient = usuarioClient;
        this.acervoClient = acervoClient;
    }

    public EmprestimoResponseDTO criarEmprestimo(EmprestimoRequestDTO request) {

        // 1. Validar leitor
        LeitorDTO leitor = usuarioClient.buscarLeitor(request.getIdLeitor());
        if (leitor == null) {
            throw new RuntimeException("Leitor com id " + request.getIdLeitor() + " não encontrado.");
        }

        // 2. Validar exemplar
        ExemplarDTO exemplar = acervoClient.buscarExemplar(request.getIdExemplar());
        if (exemplar == null) {
            throw new RuntimeException("Exemplar com id " + request.getIdExemplar() + " não encontrado.");
        }

        // 3. Verificar disponibilidade
        if (!"DISPONIVEL".equalsIgnoreCase(exemplar.getStatus())) {
            throw new RuntimeException("Exemplar com id " + request.getIdExemplar()
                    + " não está disponível. Status atual: " + exemplar.getStatus());
        }

        // 4. Criar o empréstimo
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setIdLeitor(request.getIdLeitor());
        emprestimo.setIdExemplar(request.getIdExemplar());
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setStatus("EMPRESTADO");

        Emprestimo salvo = repository.save(emprestimo);

        // 5. Alterar status do exemplar para EMPRESTADO
        acervoClient.atualizarStatusExemplar(request.getIdExemplar(), "EMPRESTADO");

        return toResponseDTO(salvo);
    }

    public List<EmprestimoResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public EmprestimoResponseDTO buscarPorId(Long id) {
        Emprestimo emprestimo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empréstimo com id " + id + " não encontrado."));
        return toResponseDTO(emprestimo);
    }

    public EmprestimoResponseDTO devolver(Long id) {
        Emprestimo emprestimo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empréstimo com id " + id + " não encontrado."));

        if ("DEVOLVIDO".equalsIgnoreCase(emprestimo.getStatus())) {
            throw new RuntimeException("Este empréstimo já foi devolvido.");
        }

        emprestimo.setStatus("DEVOLVIDO");
        emprestimo.setDataDevolucao(LocalDate.now());

        Emprestimo salvo = repository.save(emprestimo);

        // Alterar status do exemplar para DISPONIVEL
        acervoClient.atualizarStatusExemplar(emprestimo.getIdExemplar(), "DISPONIVEL");

        return toResponseDTO(salvo);
    }

    private EmprestimoResponseDTO toResponseDTO(Emprestimo e) {
        return new EmprestimoResponseDTO(
                e.getId(),
                e.getIdLeitor(),
                e.getIdExemplar(),
                e.getDataEmprestimo(),
                e.getDataDevolucao(),
                e.getStatus()
        );
    }
}

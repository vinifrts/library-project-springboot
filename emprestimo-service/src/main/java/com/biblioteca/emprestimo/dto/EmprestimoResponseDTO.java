package com.biblioteca.emprestimo.dto;

import java.time.LocalDate;

public class EmprestimoResponseDTO {

    private Long id;
    private Integer idLeitor;
    private Long idExemplar;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private String status;

    public EmprestimoResponseDTO() {}

    public EmprestimoResponseDTO(Long id, Integer idLeitor, Long idExemplar,
                                  LocalDate dataEmprestimo, LocalDate dataDevolucao, String status) {
        this.id = id;
        this.idLeitor = idLeitor;
        this.idExemplar = idExemplar;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getIdLeitor() { return idLeitor; }
    public void setIdLeitor(Integer idLeitor) { this.idLeitor = idLeitor; }

    public Long getIdExemplar() { return idExemplar; }
    public void setIdExemplar(Long idExemplar) { this.idExemplar = idExemplar; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.biblioteca.emprestimo.dto;

public class EmprestimoRequestDTO {

    private Integer idLeitor;
    private Long idExemplar;

    public EmprestimoRequestDTO() {}

    public Integer getIdLeitor() { return idLeitor; }
    public void setIdLeitor(Integer idLeitor) { this.idLeitor = idLeitor; }

    public Long getIdExemplar() { return idExemplar; }
    public void setIdExemplar(Long idExemplar) { this.idExemplar = idExemplar; }
}

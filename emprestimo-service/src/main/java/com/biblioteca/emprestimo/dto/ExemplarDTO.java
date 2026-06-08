package com.biblioteca.emprestimo.dto;

public class ExemplarDTO {

    private Long id;
    private String status;

    public ExemplarDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.biblioteca.emprestimo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LeitorDTO {

    @JsonProperty("id_leitor")
    private Integer idLeitor;

    private String name;

    public LeitorDTO() {}

    public Integer getIdLeitor() { return idLeitor; }
    public void setIdLeitor(Integer idLeitor) { this.idLeitor = idLeitor; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

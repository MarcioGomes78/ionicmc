package com.marcio.ionicmc.dto;

import java.io.Serializable;

import org.hibernate.validator.constraints.Length;

import com.marcio.ionicmc.domain.Estado;

import jakarta.validation.constraints.NotEmpty;

public class EstadoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotEmpty(message = "Preenchimento obrigatório")
    @Length(min=5, max=80, message = "O tamanho deve estar entre 5 e 80 caracteres")
    private String name;

    public EstadoDTO() {
    }

    public EstadoDTO(Estado obj) {
        this.id = obj.getId();
        this.name = obj.getName();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

package com.newton;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Tarefa extends PanacheEntity {

    public String titulo;
    public String descricao;
    public boolean concluida;
}

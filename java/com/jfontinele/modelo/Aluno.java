package com.jfontinele.modelo;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
// @Table(name="aluno")

public class Aluno
{
    private String matricula; // primary key
    private String nome;
    private String email;
    private LocalDate dataIngresso;
    private double cr;

    // ********* Construtores *********

    public Aluno()
    {
    }

    public Aluno(String matricula, String nome, String email, LocalDate dataIngresso, double cr)
    {   this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.dataIngresso = dataIngresso;
        this.cr = cr;
    }

    // ********* Métodos do Tipo Get *********

    @Id
    @Column(name="MATRICULA")
    public String getMatricula()
    {   return matricula;
    }

    public String getNome()
    {   return nome;
    }

    public String getEmail()
    {   return email;
    }

    @Column(name="DATA_INGRESSO")
    public LocalDate getDataIngresso()
    {   return dataIngresso;
    }

    public double getCr()
    {   return cr;
    }

    // ********* Métodos do Tipo Set *********

    public void setMatricula(String matricula)
    {   this.matricula = matricula;
    }

    public void setNome(String nome)
    {   this.nome = nome;
    }

    public void setEmail(String email)
    {   this.email = email;
    }

    public void setDataIngresso(LocalDate dataIngresso)
    {   this.dataIngresso = dataIngresso;
    }

    public void setCr(double cr)
    {   this.cr = cr;
    }
}





package com.example.emprestimos.model;

import jakarta.persistence.*;



@Entity
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private  String patrimonio;
    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoEquipamento tipo;

    private boolean disponivel = true;

    public Equipamento(){

    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoEquipamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoEquipamento tipo) {
        this.tipo = tipo;
    }

    public boolean isDísponivel() {
        return disponivel;
    }

    public void setDísponivel(boolean dísponivel) {
        this.disponivel = dísponivel;
    }

    public void emprestar(){
        if(!disponivel){
            throw  new IllegalStateException("Equipamento indisponível");
        }
        disponivel = false;
    }
    public void devolver(){
        disponivel = true;
    }
}

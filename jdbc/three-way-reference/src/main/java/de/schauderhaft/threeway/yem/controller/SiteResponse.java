package de.schauderhaft.threeway.yem.controller;

import de.schauderhaft.threeway.yem.Indicateur;

import java.util.List;

public class SiteResponse {
    private Long id;
    private String numero;
    private List<Indicateur> indicateurs;

    public SiteResponse(Long id, String numero, List<Indicateur> indicateurs) {
        this.id = id;
        this.numero = numero;
        this.indicateurs = indicateurs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<Indicateur> getIndicateurs() {
        return indicateurs;
    }

    public void setIndicateurs(List<Indicateur> indicateurs) {
        this.indicateurs = indicateurs;
    }
}

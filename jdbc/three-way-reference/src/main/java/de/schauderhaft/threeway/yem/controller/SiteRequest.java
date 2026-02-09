package de.schauderhaft.threeway.yem.controller;

import java.util.List;

public class SiteRequest {
    private String numero;
    private List<Long> indicateurIds;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<Long> getIndicateurIds() {
        return indicateurIds;
    }

    public void setIndicateurIds(List<Long> indicateurIds) {
        this.indicateurIds = indicateurIds;
    }
}

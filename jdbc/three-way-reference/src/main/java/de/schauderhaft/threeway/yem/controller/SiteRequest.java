package de.schauderhaft.threeway.yem.controller;

import java.util.List;

public class SiteRequest {
    private String numero;
    private List<IndicateurLink> indicateurs;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<IndicateurLink> getIndicateurs() {
        return indicateurs;
    }

    public void setIndicateurs(List<IndicateurLink> indicateurs) {
        this.indicateurs = indicateurs;
    }

    public static class IndicateurLink {
        private Long id;
        private String valeur;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getValeur() {
            return valeur;
        }

        public void setValeur(String valeur) {
            this.valeur = valeur;
        }
    }
}

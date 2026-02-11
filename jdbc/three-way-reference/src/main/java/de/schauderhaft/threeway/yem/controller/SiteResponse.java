package de.schauderhaft.threeway.yem.controller;

import de.schauderhaft.threeway.yem.Indicateur;

import java.util.List;

public class SiteResponse {
    private Long id;
    private String numero;
    private List<IndicateurDto> indicateurs;

    public SiteResponse(Long id, String numero, List<IndicateurDto> indicateurs) {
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

    public List<IndicateurDto> getIndicateurs() {
        return indicateurs;
    }

    public void setIndicateurs(List<IndicateurDto> indicateurs) {
        this.indicateurs = indicateurs;
    }

    public static class IndicateurDto {
        private Long id;
        private String name;
        private String value;

        public IndicateurDto(Long id, String name, String value) {
            this.id = id;
            this.name = name;
            this.value = value;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }
    }
}

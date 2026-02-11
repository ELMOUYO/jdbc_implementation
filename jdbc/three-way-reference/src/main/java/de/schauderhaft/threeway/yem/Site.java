package de.schauderhaft.threeway.yem;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.MappedCollection;

import java.util.HashSet;
import java.util.Set;

public class Site {

    @Id
    final Long id;
    String numero;

    @MappedCollection(idColumn = "site_id")
    Set<IndicateurRef> indicateurRefs = new HashSet<>();

    public Site(Long id) {
        this.id = id;
    }

    /**
     *
     * @param numero
     * @return Site
     */
    public static Site create(String numero) {
        final Site site = new Site(null);
        site.numero = numero;
        return site;
    }

    /**
     * The aggregate root should take care of whatever logic is necessary to add a
     * course.
     */
    public void addIndicateur(Indicateur indicateur, String valeur) {
        final IndicateurRef indicateurRef = new IndicateurRef();
        indicateurRef.indicateurId = AggregateReference.to(indicateur.id);
        indicateurRef.valeur = valeur;
        indicateurRefs.add(indicateurRef);
    }

    public Long getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public Set<IndicateurRef> getIndicateurRefs() {
        return indicateurRefs;
    }
}

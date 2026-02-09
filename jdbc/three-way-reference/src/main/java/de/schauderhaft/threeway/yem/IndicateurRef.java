package de.schauderhaft.threeway.yem;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Table;

@Table("site_indicateur")
public class IndicateurRef {

    @Id
    Long id;

    AggregateReference<Indicateur, Long> indicateurId;

    public Long getIndicateurId() {
        return indicateurId.getId();
    }
}

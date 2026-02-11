package de.schauderhaft.threeway.yem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJdbcTest
@Sql({ "/schema.sql" })
class SiteRepositoryTest {

	@Autowired
	SiteRepository sites;

	@Autowired
	IndicateurRepository indicateurs;

	Site jens = null;

	@BeforeEach
	void setup() {

		Indicateur physics = indicateurs.save(Indicateur.create("Physics"));
		Indicateur math = indicateurs.save(Indicateur.create("Math"));
		Indicateur informatics = indicateurs.save(Indicateur.create("Informatics"));

		jens = Site.create("Jens");

		jens.addIndicateur(physics, "12");
		jens.addIndicateur(math, "10");
		jens.addIndicateur(informatics, "11");

		jens = sites.save(jens);
	}

	@Test
	void testAddTestScore() {

		Site site = sites.findById(jens.id).orElseThrow();
		assertNotNull(site);
		Indicateur math = indicateurs.findByName("Math");
		assertNotNull(math);
	}

	@Test
	void testListIndicateur() {

		Site site = sites.findById(jens.id).orElseThrow();
		assertNotNull(site);
		assertEquals(3, site.indicateurRefs.size());
		site.indicateurRefs.forEach(ref -> {
			assertNotNull(ref.getIndicateurId());
			// It should be one of the saved indicators (checking > 0 as sanity check)
			assert (ref.getIndicateurId() > 0);
		});
	}

}

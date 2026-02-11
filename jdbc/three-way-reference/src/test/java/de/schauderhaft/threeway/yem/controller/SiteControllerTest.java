package de.schauderhaft.threeway.yem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.schauderhaft.threeway.yem.Indicateur;
import de.schauderhaft.threeway.yem.IndicateurRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@Sql({ "/schema.sql" })
class SiteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private IndicateurRepository indicateurRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createSite_WithInvalidIndicateurId_ReturnsBadRequest() throws Exception {
        SiteRequest request = new SiteRequest();
        request.setNumero("S001");

        SiteRequest.IndicateurLink link = new SiteRequest.IndicateurLink();
        link.setId(0L);
        link.setValeur("test");
        request.setIndicateurs(Collections.singletonList(link));

        mockMvc.perform(post("/sites")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createSite_WithValidIndicateurId_ReturnsCreated() throws Exception {
        // 1. Create Indicateur
        Indicateur indicateur = Indicateur.create("Valid Ind");
        indicateur = indicateurRepository.save(indicateur);
        Long validId = indicateur.getId();

        // 2. Create Site with valid ID
        SiteRequest request = new SiteRequest();
        request.setNumero("S002");

        SiteRequest.IndicateurLink link = new SiteRequest.IndicateurLink();
        link.setId(validId);
        link.setValeur("100");
        request.setIndicateurs(Collections.singletonList(link));

        mockMvc.perform(post("/sites")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.indicateurs[0].id").value(validId));
    }
}

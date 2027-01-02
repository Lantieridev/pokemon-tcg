package ar.edu.utn.frc.tup.piii.configs;

import ar.edu.utn.frc.tup.piii.dtos.UserProfileResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
public class SpringDocConfigTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void getDocumentation() throws Exception {
        String responseBody = this.mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Path specs = Paths.get("docs/api_doc");
        Files.createDirectories(specs);
        Files.writeString(specs.resolve("swagger.json"), responseBody);

        assertTrue(responseBody.contains("/api/auth/"), "Legacy controller endpoints should be present in OpenAPI docs");
        assertTrue(responseBody.contains("/api/store/"), "Vertical slice adapter.in.web endpoints should be present in OpenAPI docs");
    }

    @Test
    void collectedCardSchemaDocumentsExactlyTheFieldsTheApiReturns() throws Exception {
        final UserProfileResponseDTO.CollectedCardDTO foilCard =
                new UserProfileResponseDTO.CollectedCardDTO("xy1-1", "Venusaur-EX", true, "LEGENDARIA");
        final JsonNode returned = objectMapper.readTree(objectMapper.writeValueAsString(foilCard));

        final String docs = mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        final JsonNode documented = objectMapper.readTree(docs)
                .at("/components/schemas/CollectedCardDTO/properties");

        assertTrue(returned.path("foil").asBoolean(), "The profile screen reads the foil flag from 'foil'");
        assertEquals(Set.copyOf(returned.propertyNames()), Set.copyOf(documented.propertyNames()));
    }
}

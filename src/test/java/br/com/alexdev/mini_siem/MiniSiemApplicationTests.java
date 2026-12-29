package br.com.alexdev.mini_siem;

import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
class    MiniSiemApplicationTests {

	@Container
	@ServiceConnection
	static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16");

	@Autowired
	private MockMvc mockMvc;

	@Test
	void deveRecusarIpVazio() throws Exception {
		mockMvc.perform(post("/eventos")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
                {
                  "dataHora": "2026-11-15T12:00:00Z",
                  "origem": "Login",
                  "tipo": "SQL Inject",
                  "usuario": "Alexsander",
                  "ip": ""
                }
                """))
				.andDo(print())
				.andExpect(status().isBadRequest());
	}

	@Test
	void contextLoads() {
	}

}

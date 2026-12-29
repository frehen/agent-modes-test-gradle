package dev.frehen.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(PingController.class)
class PingControllerTests {

	@Autowired
	private MockMvcTester mvc;

	@MockitoBean
	private NoteRepository notes;

	@Test
	void answersPong() {
		assertThat(mvc.get().uri("/api/ping")).hasStatusOk().hasContentTypeCompatibleWith(MediaType.TEXT_PLAIN)
			.hasBodyTextEqualTo("pong");
	}

}

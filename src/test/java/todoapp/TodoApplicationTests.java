package todoapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TodoApplicationTests {

	@LocalServerPort
	private int port;

	@Test
	void addingTodoDisplaysItInTheList() throws Exception {
		HttpClient client = HttpClient.newHttpClient();
		URI baseUri = URI.create("http://localhost:" + port);
		String form = "title=" + URLEncoder.encode("買い物", StandardCharsets.UTF_8);
		HttpRequest postRequest = HttpRequest.newBuilder(baseUri.resolve("/todos"))
				.header("Content-Type", "application/x-www-form-urlencoded")
				.POST(HttpRequest.BodyPublishers.ofString(form))
				.build();

		HttpResponse<String> postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
		assertEquals(302, postResponse.statusCode());

		HttpRequest getRequest = HttpRequest.newBuilder(baseUri).GET().build();
		HttpResponse<String> page = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
		assertTrue(page.body().contains("買い物"));
	}
}

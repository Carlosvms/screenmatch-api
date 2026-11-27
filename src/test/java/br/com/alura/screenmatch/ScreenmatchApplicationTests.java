package br.com.alura.screenmatch;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "screenmatch.menu.enabled=false")
class ScreenmatchApplicationTests {

	@Test
	void contextLoads() {
	}

}

package com.example.demo_jenkens;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoJenkensApplicationTests {

	public static Logger logger = LoggerFactory.getLogger(DemoJenkensApplicationTests.class);
	@Test
	void contextLoads() {
		logger.info("Test Case is started");
		assertEquals(true, true);
	}

}

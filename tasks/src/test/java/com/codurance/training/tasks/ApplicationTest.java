package com.codurance.training.tasks;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ApplicationTest {

	private final PrintStream originalOut = System.out;
	private final InputStream originalIn = System.in;
	private ByteArrayOutputStream capturedOut;

	@BeforeEach
	void setUpStreams() {
		capturedOut = new ByteArrayOutputStream();
		System.setOut(new PrintStream(capturedOut));
	}

	@AfterEach
	void restoreStreams() {
		System.setOut(originalOut);
		System.setIn(originalIn);
	}

	@Test
	void todoCorrecto() {
		String input = String.join("\n", "help", "quit") + "\n";
		System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

		TaskList.main(new String[] {});

		String output = capturedOut.toString();
		assertTrue(output.contains("Commands:"));
	}

	@Test
	void enseñaAyuda() {
		String output = runSession("help", "quit");
		assertTrue(output.contains("Commands:"));
	}

	public String runSession(String... commands) {
        String script = String.join("\n", commands) + "\n";
        System.setIn(new ByteArrayInputStream(script.getBytes(StandardCharsets.UTF_8)));
        TaskList.main(new String[]{});
        return capturedOut.toString(StandardCharsets.UTF_8);
    }
}
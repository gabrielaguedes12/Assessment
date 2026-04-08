package org.example;

import org.junit.jupiter.api.Test;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    String BASE_URL = "http://localhost:7000";

    // 1. Teste /hello
    @Test
    void testHello() throws Exception {
        URL url = new URL(BASE_URL + "/hello");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        int status = con.getResponseCode();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String response = in.readLine();

        assertEquals(200, status);
        assertEquals("Hello, Javalin!", response);
    }

    // 2. Teste POST /usuarios
    @Test
    void testCriarUsuario() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setDoOutput(true);
        con.setRequestProperty("Content-Type", "application/json");

        String json = "{\"nome\":\"Teste\",\"email\":\"teste@email.com\",\"idade\":20}";

        OutputStream os = con.getOutputStream();
        os.write(json.getBytes());

        int status = con.getResponseCode();

        assertEquals(201, status);
    }

    // 3. Teste GET por email
    @Test
    void testBuscarUsuario() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios/teste@email.com");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        int status = con.getResponseCode();

        assertEquals(200, status);
    }

    // 4. Teste GET lista
    @Test
    void testListarUsuarios() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String response = in.readLine();

        assertNotNull(response);
        assertTrue(response.contains("Teste"));
    }
}
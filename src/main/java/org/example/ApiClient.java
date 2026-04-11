package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {

    private static final String BASE_URL = "http://localhost:7000";

    public static void criarUsuario() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setDoOutput(true);
        con.setRequestProperty("Content-Type", "application/json");

        String json = "{\"nome\":\"Gabriela\",\"email\":\"gabs@email.com\",\"idade\":22}";

        OutputStream os = con.getOutputStream();
        os.write(json.getBytes());
        os.flush();
        os.close();

        int status = con.getResponseCode();
        System.out.println("POST Status: " + status);
    }

    public static void listarUsuarios() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }

        in.close();

        System.out.println("Lista de usuários: " + response);
    }

    public static void buscarUsuario() throws Exception {
        URL url = new URL(BASE_URL + "/usuarios/gabs@email.com");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        int status = con.getResponseCode();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String response = in.readLine();

        in.close();

        System.out.println("GET Status: " + status);
        System.out.println("Usuário encontrado: " + response);
    }

    public static void statusApi() throws Exception {
        URL url = new URL(BASE_URL + "/status");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String response = in.readLine();

        in.close();

        System.out.println("Status da API: " + response);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== CRIANDO USUÁRIO ===");
        criarUsuario();

        System.out.println("\n=== LISTANDO USUÁRIOS ===");
        listarUsuarios();

        System.out.println("\n=== BUSCANDO USUÁRIO ===");
        buscarUsuario();

        System.out.println("\n=== STATUS DA API ===");
        statusApi();
    }
}
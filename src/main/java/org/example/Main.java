package org.example;

import io.javalin.Javalin;

import java.time.Instant;
import java.util.*;

public class Main {

    static List<Usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {

        Javalin app = Javalin.create().start(7000);

        app.get("/hello", ctx -> {
            ctx.result("Hello, Javalin!");
        });

        app.get("/status", ctx -> {
            Map<String, String> response = new HashMap<>();
            response.put("status", "ok");
            response.put("timestamp", Instant.now().toString());

            ctx.json(response);
        });

        app.post("/echo", ctx -> {
            Map body = ctx.bodyAsClass(Map.class);
            ctx.json(body);
        });

        app.get("/saudacao/{nome}", ctx -> {
            String nome = ctx.pathParam("nome");

            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Olá, " + nome + "!");

            ctx.json(response);
        });


        app.post("/usuarios", ctx -> {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);

            usuarios.add(usuario);

            ctx.status(201); // Created
        });

        app.get("/usuarios", ctx -> {
            ctx.json(usuarios);
        });

        app.get("/usuarios/{email}", ctx -> {

            String email = ctx.pathParam("email");

            Usuario encontrado = null;

            for (Usuario u : usuarios) {
                if (u.getEmail().equals(email)) {
                    encontrado = u;
                    break;
                }
            }

            if (encontrado != null) {
                ctx.json(encontrado);
            } else {
                ctx.status(404); // Not Found
            }
        });
    }
}
package br.com.projetomensal04.service;

import br.com.projetomensal04.model.Endereco;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ViaCepService {

    public static Endereco buscarPorCep(String cep) {
        try {
            String urlStr = "https://viacep.com.br/ws/" + cep + "/json/";
            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            if (json.has("erro")) {
                return null;
            }

            Endereco end = new Endereco();
            end.setRua(json.optString("logradouro"));
            end.setBairro(json.optString("bairro"));
            end.setCidade(json.optString("localidade"));
            end.setCep(json.optString("cep"));

            return end;

        } catch (Exception e) {
            System.out.println("Erro ao buscar CEP: " + e.getMessage());
            return null;
        }
    }
}

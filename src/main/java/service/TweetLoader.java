/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import model.Tweet;
import java.util.List;
import java.util.function.Supplier;

public class TweetLoader {

    public Supplier<List<Tweet>> crearLectorTweets(String rutaArchivo) {

        return () -> {
            List<Tweet> lista = new ArrayList<>();

            try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

                String linea;

                while ((linea = br.readLine()) != null) {
                    // Saltar encabezado si existe
                    if (linea.startsWith("tweet_id")) continue;

                    String[] partes = linea.split(",", 4);

                    if (partes.length >= 4) {
                        try {
                            int id = Integer.parseInt(partes[0].trim());
                            String entidad = partes[1].trim();
                            String sentimiento = partes[2].trim();
                            String texto = partes[3].trim();

                            lista.add(new Tweet(id, entidad, sentimiento, texto));
                        } catch (NumberFormatException e) {
                            
                        }
                    }
                }


            } catch (Exception e) {
                e.printStackTrace();
            }

            return lista;
        };
    }

}


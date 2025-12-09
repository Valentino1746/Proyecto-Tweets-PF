/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import model.Tweet;
import report.ReportGenerator;
import service.TweetAnalyticsService;
import service.TweetLoader;
import service.TextTransformService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Runnable pipelinePrincipal = () -> {

            TweetLoader loader = new TweetLoader();
            TextTransformService transformer = new TextTransformService();
            TweetAnalyticsService analytics = new TweetAnalyticsService();
            ReportGenerator reporter = new ReportGenerator();

            // 1) Leer datos con Supplier
            var lector = loader.crearLectorTweets("data/tweets.csv");
            List<Tweet> tweetsOriginales = lector.get();

            // 2) Function para limpiar menciones @usuario
            Function<Tweet, Tweet> limpiarArrobas = t -> {
                String nuevoTexto = t.getTexto().replaceAll("@\\w+", "");
                return new Tweet(t.getId(), t.getEntidad(), t.getSentimiento(), nuevoTexto);
            };

            // 3) Transformar tweets
            List<Tweet> tweetsLimpios = transformer.transformarTweets(tweetsOriginales, limpiarArrobas);

            // 4) Guardar tweets limpios
            reporter.guardarTweetsLimpios(tweetsLimpios, "output/tweets_limpios.txt");

            // 5) Estadísticas
            double promedioPositivos = analytics.calcularPromedioLongitud(tweetsLimpios, "positive");
            Map<String, Long> conteo = analytics.contarTweetsPorSentimiento(tweetsLimpios);

            String resumen = "Promedio positivos: " + promedioPositivos +
                    "\nConteo por sentimiento: " + conteo.toString();

            reporter.guardarResumenEstadisticas(resumen, "output/resumen_estadisticas.txt");
            
            System.out.println("Tweets cargados: " + tweetsOriginales.size());

        };

        pipelinePrincipal.run();
    }
}


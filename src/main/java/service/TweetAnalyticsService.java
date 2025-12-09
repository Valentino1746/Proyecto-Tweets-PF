/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.Tweet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TweetAnalyticsService {

    public void procesarTweets(List<Tweet> tweets,
                               Function<Tweet, Tweet> transformacion,
                               Consumer<Tweet> accionFinal) {

        tweets.stream()
                .map(transformacion)
                .forEach(accionFinal);
    }

    public double calcularPromedioLongitud(List<Tweet> tweets, String sentimiento) {
        return tweets.stream()
                .filter(t -> t.getSentimiento().equalsIgnoreCase(sentimiento))
                .mapToInt(t -> t.getTexto().length())
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> contarTweetsPorSentimiento(List<Tweet> tweets) {
        return tweets.stream()
                .collect(Collectors.groupingBy(
                        Tweet::getSentimiento,
                        Collectors.counting()
                ));
    }
}

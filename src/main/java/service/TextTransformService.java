/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.Tweet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TextTransformService {

    public List<Tweet> transformarTweets(List<Tweet> tweets,
                                         Function<Tweet, Tweet> transformacion) {

        return tweets.stream()
                .map(transformacion)
                .collect(Collectors.toList());
    }
}


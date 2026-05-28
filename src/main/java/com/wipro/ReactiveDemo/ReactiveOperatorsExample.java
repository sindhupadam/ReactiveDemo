package com.wipro.ReactiveDemo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public class ReactiveOperatorsExample {

    public static void main(String[] args) {

        Flux<String> students = Flux.just(
                "sahithi",
                "ramya",
                "amala",
                "riya",
                "akshu"
        );

        Mono<List<String>> result = students

                // filter names starting with r
                .filter(name -> name.startsWith("r"))

                // convert to uppercase
                .map(String::toUpperCase)

                // print each value
                .doOnNext(System.out::println)

                // add welcome text
                .flatMap(name ->
                        Mono.just("Welcome " + name)
                )

                // convert Flux to List
                .collectList();

        result.subscribe(System.out::println);
    }
}
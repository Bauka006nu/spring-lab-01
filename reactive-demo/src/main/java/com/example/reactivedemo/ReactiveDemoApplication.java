package com.example.reactivedemo;

import java.time.Duration;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@SpringBootApplication
@RestController
public class ReactiveDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReactiveDemoApplication.class, args);
    }

    @GetMapping("/slow")
    public Mono slow() {
        return Mono.delay(Duration.ofMillis(350))
                .map(t -> Map.of("ok", true, "thread", Thread.currentThread().getName()));
    }

    @GetMapping("/blocking")
    public Mono blocking() throws InterruptedException {
        Thread.sleep(350);
        return Mono.just(Map.of("ok", true, "thread", Thread.currentThread().getName()));
    }

    @GetMapping("/blocking-fixed")
    public Mono blockingFixed() {
        return Mono.fromCallable(() -> {
                    Thread.sleep(350);
                    return Map.of("ok", true, "thread", Thread.currentThread().getName());
                })
                .subscribeOn(Schedulers.boundedElastic());
    }
}
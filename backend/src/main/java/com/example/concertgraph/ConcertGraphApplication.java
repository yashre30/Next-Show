package com.example.concertgraph;

import com.example.concertgraph.catalog.SampleCatalog;
import com.example.concertgraph.graph.ArtistGraph;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ConcertGraphApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcertGraphApplication.class, args);
    }

    @Bean
    ArtistGraph artistGraph() {
        return SampleCatalog.buildGraph();
    }
}

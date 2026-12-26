package com.example.concertgraph.web;

import com.example.concertgraph.graph.ArtistGraph;
import com.example.concertgraph.graph.Recommendation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    private static final int MAX_HOPS = 4;

    private final ArtistGraph graph;

    public RecommendationController(ArtistGraph graph) {
        this.graph = graph;
    }

    @GetMapping("/artists")
    public List<String> artists() {
        return graph.artistNames();
    }

    @GetMapping("/recommendations")
    public List<Recommendation> recommendations(
            @RequestParam(name = "artist") String artist,
            @RequestParam(name = "hops", defaultValue = "2") int hops) {

        if (hops < 1 || hops > MAX_HOPS) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "hops must be between 1 and " + MAX_HOPS);
        }
        if (graph.find(artist).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown artist: " + artist);
        }
        return graph.recommend(artist, hops);
    }
}

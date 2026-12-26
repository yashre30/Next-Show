package com.example.concertgraph.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * Undirected graph of artists. Two artists are connected when they share a genre or a listener.
 */
public class ArtistGraph {

    private final Map<String, Artist> artists = new LinkedHashMap<>();
    private final Map<String, Set<String>> adjacency = new HashMap<>();

    public void addArtist(Artist artist) {
        artists.put(artist.name(), artist);
        adjacency.computeIfAbsent(artist.name(), k -> new HashSet<>());
    }

    public void connect(String a, String b) {
        adjacency.get(a).add(b);
        adjacency.get(b).add(a);
    }

    public Optional<Artist> find(String name) {
        return Optional.ofNullable(artists.get(name));
    }

    public List<String> artistNames() {
        return artists.keySet().stream().sorted().toList();
    }

    /**
     * Breadth-first search from {@code start}, stopping at {@code maxHops}.
     * BFS visits artists in order of distance, so each artist is reached by its shortest path.
     */
    public List<Recommendation> recommend(String start, int maxHops) {
        Map<String, Integer> distance = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        List<Recommendation> result = new ArrayList<>();

        distance.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            int currentDistance = distance.get(current);
            if (currentDistance == maxHops) {
                continue;
            }

            for (String neighbor : adjacency.getOrDefault(current, Set.of())) {
                if (distance.containsKey(neighbor)) {
                    continue;
                }
                distance.put(neighbor, currentDistance + 1);
                queue.add(neighbor);
                result.add(new Recommendation(
                        neighbor,
                        currentDistance + 1,
                        current,
                        sharedGenres(current, neighbor)));
            }
        }

        // Adjacency is a HashSet, so sort to get a stable order: nearest first, then by name.
        result.sort(Comparator.comparingInt(Recommendation::hops)
                .thenComparing(Recommendation::name));
        return result;
    }

    private List<String> sharedGenres(String a, String b) {
        Set<String> shared = new TreeSet<>(artists.get(a).genres());
        shared.retainAll(artists.get(b).genres());
        return List.copyOf(shared);
    }
}

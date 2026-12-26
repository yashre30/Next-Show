package com.example.concertgraph.catalog;

import com.example.concertgraph.graph.Artist;
import com.example.concertgraph.graph.ArtistGraph;

import java.util.List;
import java.util.Set;

/**
 * Hard-coded sample data. Listener IDs are made up; genres are approximate.
 * Replace this with a database or an import later.
 */
public final class SampleCatalog {

    private SampleCatalog() {
    }

    public static ArtistGraph buildGraph() {
        List<Artist> artists = List.of(
                new Artist("Radiohead", Set.of("alternative rock", "art rock"), Set.of("u1", "u2", "u3")),
                new Artist("Coldplay", Set.of("alternative rock", "pop"), Set.of("u2", "u4", "u5")),
                new Artist("Arctic Monkeys", Set.of("indie rock", "garage rock"), Set.of("u3", "u6", "u7")),
                new Artist("Muse", Set.of("alternative rock", "progressive rock"), Set.of("u5", "u8")),
                new Artist("The Killers", Set.of("indie rock", "new wave"), Set.of("u6", "u9")),
                new Artist("Lana Del Rey", Set.of("pop", "indie pop"), Set.of("u10", "u11")),
                new Artist("Billie Eilish", Set.of("pop", "electropop"), Set.of("u11", "u12")),
                new Artist("Daft Punk", Set.of("electronic", "house"), Set.of("u13", "u14")),
                new Artist("Massive Attack", Set.of("trip hop", "electronic"), Set.of("u14", "u15")),
                new Artist("Portishead", Set.of("trip hop"), Set.of("u15", "u16")),
                new Artist("Adele", Set.of("pop", "soul"), Set.of("u4", "u17")),
                new Artist("Amy Winehouse", Set.of("soul", "jazz"), Set.of("u17", "u18"))
        );

        ArtistGraph graph = new ArtistGraph();
        artists.forEach(graph::addArtist);

        // Connect every pair that shares a genre or a listener.
        for (int i = 0; i < artists.size(); i++) {
            for (int j = i + 1; j < artists.size(); j++) {
                Artist a = artists.get(i);
                Artist b = artists.get(j);
                if (shareAny(a.genres(), b.genres()) || shareAny(a.listeners(), b.listeners())) {
                    graph.connect(a.name(), b.name());
                }
            }
        }
        return graph;
    }

    private static boolean shareAny(Set<String> x, Set<String> y) {
        return x.stream().anyMatch(y::contains);
    }
}

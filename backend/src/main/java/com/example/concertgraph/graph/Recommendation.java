package com.example.concertgraph.graph;

import java.util.List;

/**
 * One artist found by BFS.
 *
 * @param name          the recommended artist
 * @param hops          distance from the starting artist
 * @param via           the artist one step closer, the one BFS reached this artist from
 * @param sharedGenres  genres shared with "via"; empty means they connect through listeners
 */
public record Recommendation(String name, int hops, String via, List<String> sharedGenres) {
}

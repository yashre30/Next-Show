package com.example.concertgraph.graph;

import java.util.Set;

/**
 * An artist with the genres they belong to and the IDs of listeners who follow them.
 */
public record Artist(String name, Set<String> genres, Set<String> listeners) {
}

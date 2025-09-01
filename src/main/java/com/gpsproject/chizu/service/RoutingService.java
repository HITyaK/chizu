package com.gpsproject.chizu.service;

import com.gpsproject.chizu.model.MapNode;
import com.gpsproject.chizu.model.RoadSegment;
import com.gpsproject.chizu.repository.RoadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.jgrapht.graph.DefaultDirectedWeightedGraph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.GraphPath;


import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

@Service
public class RoutingService {
    @Autowired
    private RoadRepository roadRepository;
    private DefaultDirectedWeightedGraph<MapNode, DefaultWeightedEdge> graph;


    public List<RoadSegment> loadAllRoads(){
        List<Object[]> rows = roadRepository.fetchRoadSegments();
        List<RoadSegment> segments = new ArrayList<>();

        for(Object [] row: rows){
            double startLat = ((Number) row[0]).doubleValue();
            double startLon = ((Number) row[1]).doubleValue();
            double endLat = ((Number) row[2]).doubleValue();
            double endLon = ((Number) row[3]).doubleValue();
            double length = ((Number) row[4]).doubleValue();

            MapNode start = new MapNode(startLat , startLon);
            MapNode end = new MapNode(endLat , endLon);

            segments.add(new RoadSegment(start , end , length));
        }

        System.out.println("Loaded "+segments.size()+" road segments from DB");
        return segments;
    }


    public DefaultDirectedWeightedGraph<MapNode , DefaultWeightedEdge> buildGraph(){
        List<RoadSegment> segments = loadAllRoads();
        graph = new DefaultDirectedWeightedGraph<>(DefaultWeightedEdge.class);

        for(RoadSegment rs : segments){
            graph.addVertex(rs.getStart());
            graph.addVertex(rs.getEnd());
            DefaultWeightedEdge edge = graph.addEdge(rs.getStart() , rs.getEnd());

            if(edge != null){
                graph.setEdgeWeight(edge , rs.getLength());
            }
        }
        return graph;
    }

    public MapNode findNearestNode(double lat, double lon) {
        if (graph == null) {
            buildGraph();
        }
        MapNode target = new MapNode(lat, lon);
        MapNode nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (MapNode node : graph.vertexSet()) {
            double dist = distanceInMeters(lat, lon, node.getLatitude(), node.getLongitude());
            if (dist < minDistance) {
                minDistance = dist;
                nearest = node;
            }
        }
        return nearest;
    }

    private double distanceInMeters(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000;  // Earth radius in meters
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                   Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }

    public List<MapNode> findShortestPath(MapNode src , MapNode dst){
        DefaultDirectedWeightedGraph<MapNode, DefaultWeightedEdge> graph = buildGraph();
        DijkstraShortestPath<MapNode, DefaultWeightedEdge> dijkstra = new DijkstraShortestPath<>(graph);

        if (src == null || dst == null) {
            System.out.println("Source or destination node was not found!");
            return Collections.emptyList();
        }
        GraphPath<MapNode, DefaultWeightedEdge> path = dijkstra.getPath(src, dst);
        if (path != null) {
            return path.getVertexList();
        } else {
            return Collections.emptyList();
        }
    }
}

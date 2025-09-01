package com.gpsproject.chizu.controller;

import com.gpsproject.chizu.model.MapNode;
import com.gpsproject.chizu.service.RoutingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.List;

@RestController
public class RouteController {

    @Autowired
    private RoutingService routingService;
    
    @GetMapping("/route")
    public List<MapNode> getRoute(
        @RequestParam double srcLat,
        @RequestParam double srcLon,
        @RequestParam double destLat,
        @RequestParam double destLon ){

        MapNode src = routingService.findNearestNode(srcLat, srcLon);
        MapNode dst = routingService.findNearestNode(destLat, destLon);

        if (src == null || dst == null) {
            // Log a message, return empty list rather than error!
            return Collections.emptyList();
        }
        return routingService.findShortestPath(src, dst);
    }
}

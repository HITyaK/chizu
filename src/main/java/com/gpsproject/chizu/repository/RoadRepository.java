package com.gpsproject.chizu.repository;
/* 
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Component;
import java.util.List;


import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

*/
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoadRepository{

    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> fetchRoadSegments() {
        String sql = """
            SELECT 
                ST_Y(ST_StartPoint(way)) AS startLat,
                ST_X(ST_StartPoint(way)) AS startLon,
                ST_Y(ST_EndPoint(way))   AS endLat,
                ST_X(ST_EndPoint(way))   AS endLon,
                ST_Length(way::geography) AS length
            FROM planet_osm_line
            WHERE highway IS NOT NULL
        """;

        Query query = entityManager.createNativeQuery(sql);
        return query.getResultList();
    }
}

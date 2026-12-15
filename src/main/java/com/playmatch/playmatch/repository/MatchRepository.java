package com.playmatch.playmatch.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.playmatch.playmatch.entity.Match;
import com.playmatch.playmatch.enums.SportType;

public interface MatchRepository extends JpaRepository<Match, String>, JpaSpecificationExecutor<Match> {

    boolean existsByTitleAndSport(String title,
            SportType sport);

    @Query(value = """
    SELECT *
    FROM matches m
    WHERE ST_DWithin(
        m.location::geography,
        ST_SetSRID(
            ST_MakePoint(:longitude, :latitude),
            4326
        )::geography,
        :radiusMeters
    )
    """, nativeQuery = true)
    List<Match> findMatchesWithinRadius(
            @Param("latitude") double latitude,
            @Param("longitude") double longitude,
            @Param("radiusMeters") double radiusMeters
    );
}

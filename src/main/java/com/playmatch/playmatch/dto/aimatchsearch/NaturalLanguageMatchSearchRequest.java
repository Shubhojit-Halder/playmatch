package com.playmatch.playmatch.dto.aimatchsearch;

public record NaturalLanguageMatchSearchRequest(
        String query,
        Double latitude,
        Double longitude
) {}

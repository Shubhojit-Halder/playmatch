package com.playmatch.playmatch.dto.aimatchsearch;
import com.playmatch.playmatch.enums.SportType;
import java.time.LocalDateTime;

public record MatchSearchIntent(
        SportType sport,
        String title,
        LocalDateTime from,
        LocalDateTime to,
        Double radiusKms
) {}

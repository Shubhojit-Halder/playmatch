package com.playmatch.playmatch.dto.booking;

import com.playmatch.playmatch.enums.IdempotencyStatus;

public record IdempotencyResponse(
        IdempotencyStatus status,
        BookingResponse response
) {
}
package com.quant.cast.model;

import java.time.OffsetDateTime;

public record CookieLogEntry(
        String cookie,
        OffsetDateTime timestamp
) {
    
}
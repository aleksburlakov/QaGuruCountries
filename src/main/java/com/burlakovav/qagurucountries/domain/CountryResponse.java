package com.burlakovav.qagurucountries.domain;

import java.util.UUID;

public record CountryResponse(UUID id,
                              String code,
                              String name) {
}
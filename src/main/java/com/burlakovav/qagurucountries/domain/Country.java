package com.burlakovav.qagurucountries.domain;

import java.util.UUID;

public record Country(UUID id,
                      String code,
                      String name) {
}
package com.learning.jpa.repository;

import java.math.BigDecimal;

/** DTO projection: only the columns we need, no entity, no persistence context overhead. */
public record BookSummary(String title, String authorName, BigDecimal price) { }

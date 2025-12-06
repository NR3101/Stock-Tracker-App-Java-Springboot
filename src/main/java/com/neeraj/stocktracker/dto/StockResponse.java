package com.neeraj.stocktracker.dto;

import lombok.Builder;

@Builder
public record StockResponse(
        String symbol,
        Double price,
        String latestTradingDay
) {
}
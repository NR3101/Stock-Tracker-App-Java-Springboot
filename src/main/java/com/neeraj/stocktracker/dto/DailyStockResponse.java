package com.neeraj.stocktracker.dto;

public record DailyStockResponse(
        String date,
        Double open,
        Double close,
        Double high,
        Double low,
        Long volume
) {
}

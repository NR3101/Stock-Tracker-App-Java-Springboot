package com.neeraj.stocktracker.controller;

import com.neeraj.stocktracker.dto.*;
import com.neeraj.stocktracker.entity.FavoriteStock;
import com.neeraj.stocktracker.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;

    @GetMapping("/{stockSymbol}")
    public StockResponse getStock(@PathVariable String stockSymbol) {
        return stockService.getStockForSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{stockSymbol}/overview")
    public StockOverviewResponse getStockOverview(@PathVariable String stockSymbol) {
        return stockService.getStockOverviewForSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{stockSymbol}/history")
    public List<DailyStockResponse> getStockHistory(@PathVariable String stockSymbol,
                                                    @RequestParam(defaultValue = "30") int days) {
        return stockService.getStockHistoryForSymbol(stockSymbol.toUpperCase(), days);
    }

    @PostMapping("/favorites")
    public ResponseEntity<FavoriteStock> addFavoriteStock(@RequestBody FavoriteStockRequest request) {
        FavoriteStock savedStock = stockService.addFavoriteStock(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStock);
    }

    @GetMapping("/favorites")
    public List<StockResponse> getFavoritesWithPrices() {
        return stockService.getFavoritesWithLivePrices();
    }
}

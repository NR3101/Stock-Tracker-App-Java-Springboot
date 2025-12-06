package com.neeraj.stocktracker.service;

import com.neeraj.stocktracker.client.StockClient;
import com.neeraj.stocktracker.dto.*;
import com.neeraj.stocktracker.entity.FavoriteStock;
import com.neeraj.stocktracker.exceptions.FavoriteAlreadyExistsException;
import com.neeraj.stocktracker.repository.FavoriteStockRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockClient stockClient;
    private final FavoriteStockRepository favoriteStockRepository;

    @Cacheable(value = "stock", key = "#stockSymbol")
    public StockResponse getStockForSymbol(String stockSymbol) {
        AlphaVantageResponse response = stockClient.getStockQuote(stockSymbol);

        return StockResponse.builder()
                .symbol(response.globalQuote().symbol())
                .price(Double.parseDouble(response.globalQuote().price()))
                .latestTradingDay(response.globalQuote().latestTradingDay())
                .build();
    }

    public StockOverviewResponse getStockOverviewForSymbol(String stockSymbol) {
        return stockClient.getStockOverview(stockSymbol);
    }

    public List<DailyStockResponse> getStockHistoryForSymbol(String symbol, int days) {
        StockHistoryResponse response = stockClient.getStockHistory(symbol);

        return response.timeSeries().entrySet().stream()
                .limit(days)
                .map(entry -> {
                    var date = entry.getKey();
                    var dailyPrice = entry.getValue();
                    return new DailyStockResponse(
                            date,
                            Double.parseDouble(dailyPrice.open()),
                            Double.parseDouble(dailyPrice.close()),
                            Double.parseDouble(dailyPrice.high()),
                            Double.parseDouble(dailyPrice.low()),
                            Long.parseLong(dailyPrice.volume())
                    );
                }).toList();
    }

    @Transactional
    public FavoriteStock addFavoriteStock(FavoriteStockRequest request) {
        if (favoriteStockRepository.existsByStockSymbol(request.getStockSymbol().toUpperCase())) {
            throw new FavoriteAlreadyExistsException(request.getStockSymbol().toUpperCase());
        }

        FavoriteStock favoriteStock = FavoriteStock.builder()
                .stockSymbol(request.getStockSymbol().toUpperCase())
                .build();
        return favoriteStockRepository.save(favoriteStock);
    }

    public List<StockResponse> getFavoritesWithLivePrices() {
        List<FavoriteStock> favoriteStocks = favoriteStockRepository.findAll();

        return favoriteStocks.stream()
                .map(stock -> getStockForSymbol(stock.getStockSymbol()))
                .toList();
    }
}

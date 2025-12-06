package com.neeraj.stocktracker.repository;

import com.neeraj.stocktracker.entity.FavoriteStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoriteStockRepository extends JpaRepository<FavoriteStock, Long> {
    Boolean existsByStockSymbol(String stockSymbol);
}
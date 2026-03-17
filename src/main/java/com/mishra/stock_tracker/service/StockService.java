package com.mishra.stock_tracker.service;

import com.mishra.stock_tracker.client.StockClient;
import com.mishra.stock_tracker.dto.*;
import com.mishra.stock_tracker.entity.FavouriteStock;
import com.mishra.stock_tracker.exception.FavouriteStockAlreadyExistsException;
import com.mishra.stock_tracker.repository.FavouriteStockRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockService {

    private StockClient stockClient;
    private FavouriteStockRepository repo;

    public StockService(StockClient stockClient, FavouriteStockRepository repo) {
        this.stockClient = stockClient;
        this.repo = repo;
    }


    @Cacheable(value="stocks",key = "#stockSymbol")
    public StockResponse getStockSymbol(String stockSymbol){
        AlphaVantageResponse response=stockClient.getStockQuote(stockSymbol);
        return StockResponse.builder()
                .symbol(response.globalQuote().symbol())
                .price(Double.parseDouble(response.globalQuote().price()))
                .lastUpdated(response.globalQuote().latestTradingday())
                .build();

    }
    public StockOverviewResponse getStockOverviewSymbol(String symbol){
        return stockClient.getStockOverview(symbol);
    }

    public List<DailyStockResponse> getHistory(String symbol,int days){
        StockHistoryResponse response = stockClient.getStockHistory(symbol);

        return response.timeSeries().entrySet().stream()
                .limit(days)
                .map(entry -> {
                    var date = entry.getKey();
                    var daily=entry.getValue();
                    return new DailyStockResponse(
                            date,
                            Double.parseDouble(daily.open()),
                            Double.parseDouble(daily.close()),
                            Double.parseDouble(daily.high()),
                            Double.parseDouble(daily.low()),
                            Long.parseLong(daily.volume())

                    );
                }).collect(Collectors.toList());

    }
    @Transactional
    public FavouriteStock addFavourite(String symbol){
        if(repo.existsBySymbol(symbol)){
            throw new FavouriteStockAlreadyExistsException(symbol);
        }

        FavouriteStock favouriteStock=FavouriteStock.builder()
                .symbol(symbol)
                .build();

        return repo.save(favouriteStock);

    }

    public List<StockResponse> getFavouritesWithLivePrices(){
        List<FavouriteStock> fav=repo.findAll();
        return fav.stream()
                .map(favourite -> getStockSymbol(favourite.getSymbol()))
                .collect(Collectors.toList());
    }
}

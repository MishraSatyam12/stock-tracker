package com.mishra.stock_tracker.controller;

import com.mishra.stock_tracker.dto.DailyStockResponse;
import com.mishra.stock_tracker.dto.FavouriteStockRequest;
import com.mishra.stock_tracker.dto.StockOverviewResponse;
import com.mishra.stock_tracker.dto.StockResponse;
import com.mishra.stock_tracker.entity.FavouriteStock;
import com.mishra.stock_tracker.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stocks")
public class StockController {

    private StockService service;

    public StockController(StockService service) {
        this.service = service;
    }

    @GetMapping("/{stockSymbol}")
    public StockResponse getStock(@PathVariable String stockSymbol){
        return service.getStockSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{stockSymbol}/overview")
    public StockOverviewResponse getStockOverview(@PathVariable String stockSymbol){
        return service.getStockOverviewSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{symbol}/history")
    public List<DailyStockResponse> getStockHistory(@PathVariable String symbol,
                                                    @RequestParam(defaultValue = "30") int days){
        return service.getHistory(symbol.toUpperCase(),days);
    }

    @PostMapping("/favourites")
    public ResponseEntity<FavouriteStock> saveFavouriteStock(@RequestBody FavouriteStockRequest request){
        FavouriteStock saved=service.addFavourite(request.getSymbol());
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/favourites")
    public List<StockResponse> getFavouritesWithPrices(){
        return service.getFavouritesWithLivePrices();
    }
}

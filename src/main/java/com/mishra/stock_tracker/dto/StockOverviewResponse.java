package com.mishra.stock_tracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record StockOverviewResponse(@JsonProperty("Symbol") String symbol,
                                    @JsonProperty("Name") String name,
                                    @JsonProperty("Description") String description,
                                    @JsonProperty("Sector") String sector,
                                    @JsonProperty("Industry") String industry,
                                    @JsonProperty("MarketCapitalization") String marketCap,
                                    @JsonProperty("PERation") String peRatio,
                                    @JsonProperty("DividendYield") String dividendYield) {
}

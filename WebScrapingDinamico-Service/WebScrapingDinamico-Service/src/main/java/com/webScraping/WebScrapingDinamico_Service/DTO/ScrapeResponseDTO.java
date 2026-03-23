package com.webScraping.WebScrapingDinamico_Service.DTO;

import java.time.Instant;
import java.util.List;

public class ScrapeResponseDTO {

    private String sourceUrl;

    private int productostotales;

    private Instant scrapedAt;

    private List<ProductoDTO> producto;

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public int getProductostotales() {
        return productostotales;
    }

    public void setProductostotales(int productostotales) {
        this.productostotales = productostotales;
    }

    public Instant getScrapedAt() {
        return scrapedAt;
    }

    public void setScrapedAt(Instant scrapedAt) {
        this.scrapedAt = scrapedAt;
    }

    public List<ProductoDTO> getProducto() {
        return producto;
    }

    public void setProducto(List<ProductoDTO> producto) {
        this.producto = producto;
    }

}

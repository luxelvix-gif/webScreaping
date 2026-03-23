package com.webScraping.WebScrapingDinamico_Service.RestController;

import com.webScraping.WebScrapingDinamico_Service.Service.ScrapeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ScrapeRestController {

    @Autowired
    private ScrapeService scrapeService;

    @GetMapping("/scrape")
    public ResponseEntity<?> scrape(@RequestParam String categoria) {
        return ResponseEntity.ok(scrapeService.scrapeCategory(categoria));
    }
}

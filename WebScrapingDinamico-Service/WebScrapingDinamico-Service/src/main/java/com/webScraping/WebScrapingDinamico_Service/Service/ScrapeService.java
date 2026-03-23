package com.webScraping.WebScrapingDinamico_Service.Service;

import com.webScraping.WebScrapingDinamico_Service.DTO.ProductoDTO;
import com.webScraping.WebScrapingDinamico_Service.DTO.ScrapeResponseDTO;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class ScrapeService {

    private float parsePrecio(String rawPrice) {
        String limpio = rawPrice.replaceAll("[^0-9]", "");
        return Float.parseFloat(limpio);
    }

    public ScrapeResponseDTO scrapeCategory(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria Invalida");
        }
        String url = "https://listado.mercadolibre.com.mx/" + categoria.toLowerCase().trim();

        List<ProductoDTO> producto = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .timeout(90_000)
                    .get();

                Elements items = doc.select("li.ui-search-layout__item");

            System.out.println(items);
            String site = detectSiteFromUrl(url);
            String currencyCode = CurrencyByCountry.fromSite(site);
            for (Element item : items) {

                ProductoDTO product = new ProductoDTO();

                Element Titulo = item.selectFirst("a.poly-component__title");
                if (Titulo != null) {
                    product.setTitulo(Titulo.text());
                }

                Element Precio = item.selectFirst("span.andes-money-amount__fraction");
                if (Precio != null) {
                    product.setPrecio(parsePrecio(Precio.text())
                    );
                }

                Element Moneda = item.selectFirst("span.andes-money-amount__currency-symbol");
                if (Moneda != null) {
                    product.setMoneda(currencyCode);
                }
                Element Url = item.selectFirst("a.poly-component__title");
                if (Url != null) {
                    product.setUrl(Url.absUrl("href"));
                }

                Element ImgUrl = item.selectFirst("img");
                if (ImgUrl != null) {
                    product.setImgUrl(ImgUrl.absUrl("src"));
                }

                Element Vendedor = item.selectFirst("span.poly-component__seller");
                if (Vendedor == null) {
                    product.setVendedor("Tienda no Verificadad");
                }else if (Vendedor != null) {
                    product.setVendedor(Vendedor.text());
                }

                producto.add(product);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error al hacer scraping", e);
        }

        ScrapeResponseDTO response = new ScrapeResponseDTO();
        response.setSourceUrl(url);
        response.setProductostotales(producto.size());
        response.setScrapedAt(Instant.now());
        response.setProducto(producto);
            return response;
    }

    public enum CurrencyByCountry {

        AR("MLA", "ARS"),
        BO("MBO", "BOB"),
        BR("MLB", "BRL"),
        CL("MLC", "CLP"),
        CO("MCO", "COP"),
        CR("MCR", "CRC"),
        CU("MCU", "CUP"),
        EC("MEC", "USD"),
        SV("MSV", "USD"),
        GT("MGT", "GTQ"),
        HN("MHN", "HNL"),
        MX("MLM", "MXN"),
        NI("MNI", "NIO"),
        PA("MPA", "PAB"),
        PY("MPY", "PYG"),
        PE("MPE", "PEN"),
        DO("MRD", "DOP"),
        UY("MLU", "UYU"),
        VE("MLV", "VES");

        private final String site;
        private final String currency;

        CurrencyByCountry(String site, String currency) {
            this.site = site;
            this.currency = currency;
        }

        public String getCurrency() {
            return currency;
        }

        public static String fromSite(String site) {
            for (CurrencyByCountry c : values()) {
                if (c.site.equalsIgnoreCase(site)) {
                    return c.currency;
                }
            }
            return "UNKNOWN";
        }
    }

    private String detectSiteFromUrl(String url) {
        if (url.contains(".com.mx")) {
            return "MLM";
        }
        if (url.contains(".com.ar")) {
            return "MLA";
        }
        if (url.contains(".com.br")) {
            return "MLB";
        }
        if (url.contains(".cl")) {
            return "MLC";
        }
        if (url.contains(".com.co")) {
            return "MCO";
        }
        if (url.contains(".com.pe")) {
            return "MPE";
        }
        if (url.contains(".com.uy")) {
            return "MLU";
        }
        if (url.contains(".com.ve")) {
            return "MLV";
        }
        return "UNKNOWN";
    }
}

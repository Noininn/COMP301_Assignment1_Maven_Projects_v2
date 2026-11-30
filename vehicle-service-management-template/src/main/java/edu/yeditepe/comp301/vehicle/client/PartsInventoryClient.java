package edu.yeditepe.comp301.vehicle.client;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;

import java.math.*;

@Component
public class PartsInventoryClient {
    private final RestClient client;

    public PartsInventoryClient(RestClient.Builder b, @Value("${parts.inventory.base-url}") String url) {
        client = b.baseUrl(url).build();
    } // TODO: synchronous getPart(id) and checkAvailability(id, quantity) calls.

    public record PartResponse(Long id,String partName,BigDecimal unitPrice,int availableQuantity){

    }

    public record AvailabilityResponse(Long partId,int requestedQuantity,int availableQuantity,boolean available){

    }

}
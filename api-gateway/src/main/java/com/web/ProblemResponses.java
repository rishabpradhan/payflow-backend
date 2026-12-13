package com.web;

import com.common_utils.APIResponse;
import com.common_utils.JsonAndXmlUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collections;

@Component
public class ProblemResponses {

    public Mono<Void> write(ServerWebExchange exchange, HttpStatus status, String title, String detail){

        String correlationId = exchange.getResponse().getHeaders().getFirst("X-Correlation-Id");

        APIResponse<Object> response = APIResponse.apiResponse(
                String.valueOf(status.value()),
                status.name(),
                detail,
                Collections.emptyList(),
                correlationId
        );

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        try{
            byte[] bytes = JsonAndXmlUtils.JSON_XML_Utils.writeValueAsBytes(response);
            return exchange.getResponse().writeWith(
                    Mono.just(exchange.getResponse().bufferFactory().wrap(bytes))
            );
        } catch (JsonProcessingException e) {
            return exchange.getResponse().setComplete();
        }
    }
}

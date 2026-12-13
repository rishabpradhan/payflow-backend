package com.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.regex.Pattern;

@Component
public class GateWayFilter implements GlobalFilter, Ordered {

    private static final String HEADER = "X-Correlation-Id";

    // accept simple header from the client
    private static final Pattern SAFE_ID = Pattern.compile("[A-Za-z0-9-]{8,64}");

    private static final Logger log = LoggerFactory.getLogger(GateWayFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String requestHeader = exchange.getRequest().getHeaders().getFirst(HEADER);

        String correlationId = (requestHeader != null && SAFE_ID.matcher(requestHeader).matches()) ? requestHeader : UUID.randomUUID().toString();

        ServerHttpRequest request =exchange.getRequest().mutate()
                .headers(httpHeaders -> httpHeaders.set(HEADER, correlationId))
                .build();


        exchange.getResponse().getHeaders().set(HEADER, correlationId);

        log.info("[{}] {} {}", correlationId, request.getMethod(), request.getPath().value());

        return chain.filter(exchange.mutate().request(request).build());
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }


}

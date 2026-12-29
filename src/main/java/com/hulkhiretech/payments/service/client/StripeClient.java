package com.hulkhiretech.payments.service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.http.HttpServiceEngine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class StripeClient {

    private final HttpServiceEngine httpServiceEngine;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    public ResponseEntity<String> makeHttpCall(HttpRequest httpRequest) {
        log.info("StripeClient: Processing HTTP client call");

        if (httpRequest.getHeaders() == null) {
            httpRequest.setHeaders(new HttpHeaders());
        }

        httpRequest.getHeaders().setBasicAuth(stripeApiKey, "");

        ResponseEntity<String> response = httpServiceEngine.makeHttpCall(httpRequest);

        log.info("StripeClient: Response - {}", response.getBody());
        return response;
    }
}
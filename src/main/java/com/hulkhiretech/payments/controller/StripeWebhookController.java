package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.service.interfaces.StripeWebhookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/stripe/webhooks")
public class StripeWebhookController {

    private final StripeWebhookService stripeWebhookService;

    @PostMapping
    public String processEvent(@RequestBody String payload, @RequestHeader("Stripe-Signature") String stripeSignature) {
        log.info("StripeWebhookController: Payload length: {}", payload.length());
        return stripeWebhookService.processEvent(payload, stripeSignature);
    }
}

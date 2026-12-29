package com.hulkhiretech.payments.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.stripe.StripeCheckoutSession;
import com.hulkhiretech.payments.util.JsonUtil;
import com.stripe.model.Event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class StripeWebhookProcessAsync {

    private final JsonUtil jsonUtil;

    @Async
    public void processEventAsync(Event event) {
        log.info("StripeWebhookProcessAsync: Processing webhook event asynchronously");
        // Implement the logic to process the webhook event asynchronously

        String rawJson = event.getDataObjectDeserializer().getRawJson();
        StripeCheckoutSession checkoutSession = jsonUtil.convertJsonToObject(
                rawJson, StripeCheckoutSession.class);

        log.info("Event Data Object: {}", checkoutSession);
        if (checkoutSession != null
                && checkoutSession.getId() != null
                && Constant.PAYMENT_STATUS_PAID.equalsIgnoreCase(checkoutSession.getPaymentStatus())) {
            log.info("Payment status is PAID for session ID: {}", checkoutSession.getId());
            // TODO calling processing service for success case.
            log.info("Further call processing-service with final success status");
        } else {
            log.error("Failed to deserialize event data to StripeCheckoutSession");
        }
    }

}

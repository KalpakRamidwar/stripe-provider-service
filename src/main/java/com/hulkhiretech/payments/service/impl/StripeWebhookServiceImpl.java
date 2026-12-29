package com.hulkhiretech.payments.service.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.ErrorCodeEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;
import com.hulkhiretech.payments.service.StripeWebhookProcessAsync;
import com.hulkhiretech.payments.service.interfaces.StripeWebhookService;
import com.stripe.StripeClient;
import com.stripe.model.Event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementation of StripeWebhookService for handling Stripe webhook events.
 */
@Slf4j
@Service
@RequiredArgsConstructor 
public class StripeWebhookServiceImpl implements StripeWebhookService {

    private static final List<String> SUCCESSFUL_CHECKOUT_EVENT_TYPES = Arrays.asList(
            "checkout.session.completed",
            "checkout.session.async_payment_succeeded");

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Value("${stripe.webhook.secret}")
    private String webhookSecret;

    private final StripeWebhookProcessAsync stripeWebhookProcessAsync;

    @Override
    public String processEvent(String requestBody, String stripeSignature) {
        log.info("StripeWebhookService: Stripe Signature: {}", stripeSignature);

        StripeClient stripeClient = new StripeClient(stripeApiKey);

        Event event = null;

        try {
            event = stripeClient.constructEvent(
                    requestBody, stripeSignature, webhookSecret);
        } catch (Exception e) {
            log.error("StripeWebhookService: Invalid Stripe webhook signature. Error: {}", e.getMessage());
            throw new StripeProviderException(
                    ErrorCodeEnum.STRIPE_INVALID_SIGNATURE.getErrorCode(),
                    ErrorCodeEnum.STRIPE_INVALID_SIGNATURE.getErrorMessage(),
                    HttpStatus.BAD_REQUEST);
        }

        log.info("StripeWebhookService: Successfully verified Stripe webhook signature. Event ID: {}, Type: {}",
                event.getId(), event.getType());

        // event type check
        if (!SUCCESSFUL_CHECKOUT_EVENT_TYPES.contains(event.getType())) {
            log.info("StripeWebhookService: Ignoring webhook event with type: {}", event.getType());
            return "";
        }

        log.info("StripeWebhookService: Considering event for further Processing webhook event with type: {}",
                event.getType());

        // NEXT Process
        stripeWebhookProcessAsync.processEventAsync(event);
       
        log.info("StripeWebhookService: Asynchronous processing of Stripe webhook event initiated.");

        return "Processed - from - Service";
    }
}

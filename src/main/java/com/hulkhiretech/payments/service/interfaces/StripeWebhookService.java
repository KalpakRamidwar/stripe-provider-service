package com.hulkhiretech.payments.service.interfaces;

/**
 * Service interface for handling Stripe webhook events.
 */
public interface StripeWebhookService {

    /**
     * Process a Stripe webhook event.
     *
     * @param requestBody the raw request body
     * @param stripeSignature the Stripe signature header value
     * @return a string response after processing the event
     */
    String processEvent(String requestBody, String stripeSignature);
}

package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.pojo.CheckoutSessionRes;

public interface CheckoutSessionService {

    CheckoutSessionRes createSession(CheckoutSessionRequest request);
}

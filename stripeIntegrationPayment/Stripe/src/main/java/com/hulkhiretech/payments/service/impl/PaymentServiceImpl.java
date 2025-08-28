package com.hulkhiretech.payments.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.CreatePaymentRequest;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

	@Override
	public PaymentResponse createPayment(CreatePaymentRequest createPaymentRequest) {
		log.info("Processing payment creation|| "
				+ "createPaymentRequest: {}", createPaymentRequest);
		
		//TODO Here we need to make RestAPI call 
		//to Stripe CreateSession API & process response
		
		// TODO For now, returning a dummy response
		PaymentResponse response = new PaymentResponse();
		response.setId("dummy-session-id");
		response.setUrl("https://dummy.stripe.com/session-url");
		
		return response;
	}

}

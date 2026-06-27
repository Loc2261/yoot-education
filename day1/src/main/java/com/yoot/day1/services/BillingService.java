package com.yoot.day1.services;


import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.Billing.InvoiceCreateRequest;
import com.yoot.day1.dto.Billing.InvoiceResponse;
import com.yoot.day1.dto.Billing.PaymentCreateRequest;
import com.yoot.day1.dto.Billing.PaymentResponse;

import java.util.List;

public interface BillingService {
    InvoiceResponse createInvoice(InvoiceCreateRequest request)
            throws NotFoundException;

    List<InvoiceResponse> findInvoicesByStudent(Long studentId, String username)
            throws BadRequestException, NotFoundException;

    PaymentResponse createPayment(PaymentCreateRequest request, String username)
            throws NotFoundException, BadRequestException;
}

package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.Billing.InvoiceCreateRequest;
import com.yoot.day1.dto.Billing.InvoiceResponse;
import com.yoot.day1.services.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/billing")
public class BillingController {
    private final BillingService billingService;

    @PostMapping("/invoices")
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    public ApiResponse<InvoiceResponse> createInvoice(@RequestBody InvoiceCreateRequest request)
            throws NotFoundException {
        return ApiResponse.success("Invoice created", billingService.createInvoice(request));
    }

    @GetMapping("/students/{studentId}/invoices")
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER','PARENT')")
    public ApiResponse<List<InvoiceResponse>> findInvoicesByStudent(@PathVariable Long studentId, Principal principal)
            throws BadRequestException, NotFoundException {
        return ApiResponse.success(billingService.findInvoicesByStudent(studentId, principal.getName()));
    }
}

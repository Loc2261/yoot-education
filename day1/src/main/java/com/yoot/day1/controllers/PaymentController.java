package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.Billing.PaymentCreateRequest;
import com.yoot.day1.dto.Billing.PaymentResponse;
import com.yoot.day1.models.entity.Payment;
import com.yoot.day1.repositorys.PaymentRepository;
import com.yoot.day1.services.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class PaymentController {
    private final BillingService billingService;
    private final PaymentRepository paymentRepository;

    @PostMapping({"/payments", "/billing/payments"})
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    public ApiResponse<PaymentResponse> createPayment(
            @Valid @RequestBody PaymentCreateRequest request,
            Principal principal
    ) throws NotFoundException, BadRequestException {
        return ApiResponse.success(
                "Payment created",
                billingService.createPayment(request, principal.getName())
        );
    }

    @GetMapping("/payments/all")
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    public ApiResponse<List<Map<String, Object>>> findAll() {
        return ApiResponse.success(paymentRepository.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/payments/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    public ApiResponse<Map<String, Object>> findById(@PathVariable Long id) {
        return ApiResponse.success(toResponse(paymentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Payment not found: " + id))));
    }

    @GetMapping("/payments/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    public ApiResponse<List<Map<String, Object>>> findByStudent(@PathVariable Long studentId) {
        return ApiResponse.success(paymentRepository.findAll().stream()
                .filter(payment -> payment.getInvoice() != null
                        && payment.getInvoice().getStudent() != null
                        && payment.getInvoice().getStudent().getId().equals(studentId))
                .map(this::toResponse)
                .toList());
    }

    private Map<String, Object> toResponse(Payment payment) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", payment.getId());
        data.put("invoiceId", payment.getInvoice().getId());
        data.put("invoiceNumber", payment.getInvoice().getInvoiceCode());
        data.put("invoiceCode", payment.getInvoice().getInvoiceCode());
        data.put("studentId", payment.getInvoice().getStudent().getId());
        data.put("studentName", payment.getInvoice().getStudent().getFull_name());
        data.put("amount", payment.getPaidAmount());
        data.put("paidAmount", payment.getPaidAmount());
        data.put("paymentMethod", payment.getPaymentMethod());
        data.put("paymentDate", payment.getPaidAt());
        data.put("paidAt", payment.getPaidAt());
        data.put("paymentCode", payment.getPaymentCode());
        data.put("note", payment.getNote());
        return data;
    }
}

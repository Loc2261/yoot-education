package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.models.InvoiceStatus;
import com.yoot.day1.models.entity.TuitionInvoice;
import com.yoot.day1.repositorys.CourseClassRepository;
import com.yoot.day1.repositorys.CourseRepository;
import com.yoot.day1.repositorys.StudentRepository;
import com.yoot.day1.repositorys.TuitionInvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reports")
public class ReportController {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CourseClassRepository courseClassRepository;
    private final TuitionInvoiceRepository tuitionInvoiceRepository;

    @GetMapping("/dashboard-stats")
    @PreAuthorize("hasAnyRole('ADMIN','ACADEMIC_STAFF','CASHIER')")
    public ApiResponse<Map<String, Object>> dashboardStats() {
        LocalDate now = LocalDate.now();
        List<TuitionInvoice> invoices = tuitionInvoiceRepository.findAll();
        BigDecimal currentMonthRevenue = invoices.stream()
                .filter(invoice -> invoice.getBillingMonth() != null
                        && invoice.getBillingMonth().getYear() == now.getYear()
                        && invoice.getBillingMonth().getMonthValue() == now.getMonthValue())
                .map(TuitionInvoice::getAmountPaid)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("studentsCount", studentRepository.count());
        data.put("coursesCount", courseRepository.count());
        data.put("classesCount", courseClassRepository.count());
        data.put("currentMonthRevenue", currentMonthRevenue);
        data.put("unpaidInvoicesCount", invoices.stream().filter(invoice -> invoice.getStatus() == InvoiceStatus.UNPAID).count());
        return ApiResponse.success(data);
    }

    @GetMapping("/revenue/monthly")
    @PreAuthorize("hasAnyRole('ADMIN','ACADEMIC_STAFF','CASHIER')")
    public ApiResponse<List<Map<String, Object>>> monthlyRevenue(@RequestParam(required = false) Integer year) {
        int selectedYear = year == null ? LocalDate.now().getYear() : year;
        List<Map<String, Object>> result = new ArrayList<>();
        for (int month = 1; month <= 12; month++) {
            final int currentMonth = month;
            BigDecimal revenue = tuitionInvoiceRepository.findAll().stream()
                    .filter(invoice -> invoice.getBillingMonth() != null
                            && invoice.getBillingMonth().getYear() == selectedYear
                            && invoice.getBillingMonth().getMonthValue() == currentMonth)
                    .map(TuitionInvoice::getAmountPaid)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("year", selectedYear);
            row.put("month", currentMonth);
            row.put("revenue", revenue);
            result.add(row);
        }
        return ApiResponse.success(result);
    }

    @GetMapping("/revenue/course")
    @PreAuthorize("hasAnyRole('ADMIN','ACADEMIC_STAFF','CASHIER')")
    public ApiResponse<List<Map<String, Object>>> courseRevenue(@RequestParam(required = false) Integer year,
                                                                @RequestParam(required = false) Integer month) {
        int selectedYear = year == null ? LocalDate.now().getYear() : year;
        int selectedMonth = month == null ? LocalDate.now().getMonthValue() : month;
        Map<Long, Map<String, Object>> revenueByCourse = new LinkedHashMap<>();
        tuitionInvoiceRepository.findAll().stream()
                .filter(invoice -> invoice.getBillingMonth() != null
                        && invoice.getBillingMonth().getYear() == selectedYear
                        && invoice.getBillingMonth().getMonthValue() == selectedMonth
                        && invoice.getCourseClass() != null
                        && invoice.getCourseClass().getCourse() != null)
                .forEach(invoice -> {
                    Long courseId = invoice.getCourseClass().getCourse().getId();
                    Map<String, Object> row = revenueByCourse.computeIfAbsent(courseId, id -> {
                        Map<String, Object> data = new LinkedHashMap<>();
                        data.put("courseId", id);
                        data.put("courseName", invoice.getCourseClass().getCourse().getName());
                        data.put("revenue", BigDecimal.ZERO);
                        return data;
                    });
                    row.put("revenue", ((BigDecimal) row.get("revenue")).add(invoice.getAmountPaid() == null ? BigDecimal.ZERO : invoice.getAmountPaid()));
                });
        return ApiResponse.success(new ArrayList<>(revenueByCourse.values()));
    }
}

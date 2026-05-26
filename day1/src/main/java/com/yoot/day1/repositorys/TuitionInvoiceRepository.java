package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.TuitionInvoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TuitionInvoiceRepository extends JpaRepository<TuitionInvoice, Long> {
    java.util.List<TuitionInvoice> findByStudentId(Long studentId);

    java.util.List<TuitionInvoice> findByStudentParentId(Long parentId);
}

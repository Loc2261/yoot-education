package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
}

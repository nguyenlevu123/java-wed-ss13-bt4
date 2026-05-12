package com.example.bai4.repository;

import com.example.bai4.entity.Medicine;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class MedicineRepositoryTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private MedicineRepository medicineRepository;

    @Test
    void findExpiredMedicinesReturnsOnlyMedicinesBeforeCurrentDate() {
        LocalDate currentDate = LocalDate.of(2026, 5, 12);
        Medicine expiredMedicine = new Medicine("Paracetamol", currentDate.minusDays(1));
        Medicine expiresToday = new Medicine("Vitamin C", currentDate);
        Medicine validMedicine = new Medicine("Amoxicillin", currentDate.plusDays(10));

        entityManager.persist(expiredMedicine);
        entityManager.persist(expiresToday);
        entityManager.persist(validMedicine);
        entityManager.flush();

        List<Medicine> result = medicineRepository.findExpiredMedicines(currentDate);

        assertThat(result)
                .extracting(Medicine::getName)
                .containsExactly("Paracetamol");
    }
}

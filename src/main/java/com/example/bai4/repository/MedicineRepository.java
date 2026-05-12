package com.example.bai4.repository;

import com.example.bai4.entity.Medicine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional(readOnly = true)
public class MedicineRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Medicine> findExpiredMedicines() {
        return findExpiredMedicines(LocalDate.now());
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = entityManager.unwrap(Session.class);

        return session.createQuery(
                        "FROM Medicine m WHERE m.expiryDate < :currentDate",
                        Medicine.class
                )
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}

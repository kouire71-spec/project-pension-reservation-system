package com.kouire71.pension.api.reservation.repository;

import com.kouire71.pension.api.reservation.domain.ReservationLock;
import jakarta.persistence.EntityManager;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
@Transactional
public class ReservationLockRepository {

    private final EntityManager em;

    public void save(Long id) {

        em.persist(new ReservationLock(id));
    }
}

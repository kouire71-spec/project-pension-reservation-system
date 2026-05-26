package com.kouire71.pension.api.reservation.repository;

import com.kouire71.pension.api.reservation.domain.Reservation;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaReservationRepository {

    private final EntityManager em;

    public void save(Reservation reservation) {

        em.persist(reservation);
    }

    public Reservation findById(Long reservationId) {

        return em.find(Reservation.class, reservationId);
    }

    public List<Reservation> findAll() {

        return em.createQuery("select r from Reservation r", Reservation.class)
                .getResultList();
    }
}

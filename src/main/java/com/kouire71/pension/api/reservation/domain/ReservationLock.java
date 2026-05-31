package com.kouire71.pension.api.reservation.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ReservationLock {

    @Id
    private Long id;
}

package com.kouire71.pension.api.reservation.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReservationLock {

    @Id
    private Long id;

    public ReservationLock(Long id) {

        this.id = id;
    }
}

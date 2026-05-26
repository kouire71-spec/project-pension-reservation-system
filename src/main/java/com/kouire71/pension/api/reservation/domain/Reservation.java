package com.kouire71.pension.api.reservation.domain;

import com.kouire71.pension.api.member.domain.Member;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Reservation {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

//    연관관계 메서드
    private void setMember(Member member) {
        this.member = member;
        member.getReservations().add(this);
    }

//    생성 메서드
    public static Reservation create(Member member, LocalDate checkInDate, LocalDate checkOutDate) {

        Reservation reservation = new Reservation();

        reservation.setMember(member);
        reservation.checkInDate = checkInDate;
        reservation.checkOutDate = checkOutDate;
        reservation.status = ReservationStatus.RESERVED;

        return reservation;
    }
}

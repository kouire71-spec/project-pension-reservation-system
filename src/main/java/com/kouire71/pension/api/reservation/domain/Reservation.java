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

    /*
    연관관계는 DB가 아니라 메모리(객체 참조)에서 먼저 연결됨
    FK(member_id)는 “member 객체 안의 id 값”으로 세팅되는 것
    em.persist 1차 캐시 저장(영속상태) -> em.flush sql생성(reservation.member.getId() 꺼내서 FK 값으로 사용)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

//    연관관계 메서드
    /*
    member는 “영속 상태가 아닌 reservation 객체”를 들고 있다가 이후 em.persist, reservation이 영속 상태로 “승격”되는 것
    -> 객체는 그대로고 상태만 바뀐다, member 객체는 영속 상태의 reservation을 관리할 수 있게됨
     */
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

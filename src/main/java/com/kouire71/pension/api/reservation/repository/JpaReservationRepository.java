package com.kouire71.pension.api.reservation.repository;

import com.kouire71.pension.api.reservation.domain.Reservation;
import com.kouire71.pension.api.reservation.domain.ReservationLock;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaReservationRepository {

    private final EntityManager em;

    public void save(Reservation reservation) {

        em.persist(reservation);
    }

    /*
    락은 지정한 행(row)에만 적용된다 예컨데 em.find()로 특정 방을 잠금했을 경우 em.find()로 같은 방을 호출하는 다른 모든 트랜잭션은 대기상태가 된다
    로직 접근 자체가 차단된 것이지 그 방의 id값을 fk로 가지는 예약 행이 락이 되는 ~ 그런 전파 방식이 아님
    테스트시 같은 트랜잭션 내에서는 락을 다시 잡을 수 있음(재진입 가능) 동시성 상황에서만 문제 발생, commit시 락해제
     */

    public void lock() {

        em.find(ReservationLock.class, 1L, LockModeType.PESSIMISTIC_WRITE);
    }

    public boolean verification(LocalDate checkIn, LocalDate checkOut) {

//        ReservationLock lock = em.find(ReservationLock.class,1L, LockModeType.PESSIMISTIC_WRITE);
//        -> 검증이 락보다 먼저 실행되기에 락 → 검증 → 저장이 완전히 직렬화되도록 해야 함

//        1L은 단순한 값 반환이다
        List<Long> result = em.createQuery("""
                select 1L
                from Reservation r
                where r.checkInDate < :checkOut
                and r.checkOutDate > :checkIn
                """, Long.class)
                .setParameter("checkIn", checkIn)
                .setParameter("checkOut", checkOut)
                .setMaxResults(1)
//                .setLockMode(LockModeType.PESSIMISTIC_WRITE) -> 충돌이 없으면 락자체가 성립되지 않음
                .getResultList();

        return !result.isEmpty();
    }

    public Reservation findById(Long reservationId) {

        return em.find(Reservation.class, reservationId);
    }

    /*
    이시점에 member_id 컬럼을 가져옴 Member 엔티티는 프록시로 세팅됨 프록시 안에 member_id가 존재
    그러므로 reservation.getMember().getId();까지는 가능
    실제 Member 조회시 쿼리와 함께 프록시가 진짜 엔티티 초기화됨
     */
    public List<Reservation> findAll() {

        return em.createQuery("select r from Reservation r", Reservation.class)
                .getResultList();
    }

    /*
    join fetch는 엔티티를 가져오면서 프록시가 아닌 연관 엔티티도 같이 로딩(n + 문제 해결) fetch를 붙이지 않으면 LAZY가 유지됨 주의
    필요 없는 컬럼까지 다 가져옴, 쿼리 튜닝 한계, 컬렉션 fetch join → 중복/페이징 문제
    엔티티를 그대로 써야할때 주로 사용

    public List<Reservation> findAllWithMember() {
        return em.createQuery("select r from Reservation r join fetch r.member", Reservation.class)
                .getResultList();
    }
     */

    /*
    필요한 데이터를 조회만 하는 목적이라면 dto로 바로 조회하는것이 성능 최적화에 도움이됨
    Fetch Join = "객체 그래프 가져오기" / DTO 조회 = "데이터만 가져오기"
     */
    public List<ReservationResponseDto> findAllDto() {
        return em.createQuery(
                "select new com.kouire71.pension.api.reservation.dto.ReservationResponseDto(" +
                        "r.id, m.memberName, m.email, r.checkInDate, r.checkOutDate, r.status) " +
                        "from Reservation r join r.member m",
                ReservationResponseDto.class
        ).getResultList();
    }
}

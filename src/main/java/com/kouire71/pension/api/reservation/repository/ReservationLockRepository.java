package com.kouire71.pension.api.reservation.repository;

import com.kouire71.pension.api.reservation.domain.ReservationLock;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
@Transactional
public class ReservationLockRepository {

    private final EntityManager em;

//    비관적 락 테스트시 조회 가능한 행을 생성
    public void save(Long id) {

        em.persist(new ReservationLock(id));
    }

    /*
    락은 지정한 행(row)에만 적용된다 예컨데 em.find()로 특정 행을 잠금했을 경우 em.find()로 같은 행을 호출하는 다른 모든 트랜잭션은 대기상태가 된다
    로직 접근 자체가 차단된 것이지 그 행의 id값을 fk로 가지는 예약 행이 락이 되는 ~ 그런 전파 방식이 아님
    테스트시 같은 트랜잭션 내에서는 락을 다시 잡을 수 있음(재진입 가능) 동시성 상황에서만 문제 발생, commit시 락해제
     */
    public void lock() {

//        PESSIMISTIC_WRITE를 사용하면 DB의 SELECT FOR UPDATE 쿼리가 실행되어 row-level lock이 걸림
        em.find(ReservationLock.class, 1L, LockModeType.PESSIMISTIC_WRITE);
    }
}

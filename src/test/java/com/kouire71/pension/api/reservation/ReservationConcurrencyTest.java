package com.kouire71.pension.api.reservation;

import com.kouire71.pension.api.member.dto.MemberRequestDto;
import com.kouire71.pension.api.member.service.MemberService;
import com.kouire71.pension.api.reservation.domain.Reservation;
import com.kouire71.pension.api.reservation.dto.ReservationRequestDto;
import com.kouire71.pension.api.reservation.repository.JpaReservationRepository;
import com.kouire71.pension.api.reservation.repository.ReservationLockRepository;
import com.kouire71.pension.api.reservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@RequiredArgsConstructor
public class ReservationConcurrencyTest {

    @Autowired ReservationLockRepository reservationLockRepository;

    @Autowired MemberService memberService;

    @Autowired ReservationService reservationService;

    @Autowired JpaReservationRepository reservationRepository;

    /*
    트랜잭션의 역할
    원자성 : 둘 다 되거나 둘 다 안되거나 중간에 에러나면 전부롤백
    일관성 : DB 규칙을 항상 지킴 예약 중복 금지, 트랜잭션 끝나면 항상 정상 상태
    격리성 : 다른 트랜잭션이 중간 상태를 볼 수 없음 A가 커밋하지 않으면 B, C, D는 볼 수 없음
    지속성 : 커밋시 DB 저장됨 서버가 꺼져도 유지
     */

//    비관적 락 처리
@BeforeEach
void init() {

    reservationLockRepository.save(1L);
}

    @Test
    void 예약등록_동시성_비관적락_성공() throws InterruptedException {

        System.out.println("예약등록 동시성 비관적락 테스트");
//        given
        int threadCount = 5;
//        스레드 여러 개 만들어서 동시에 실행
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
//        모든 스레드 끝날 때까지 기다림
        CountDownLatch latch = new CountDownLatch(threadCount);

        MemberRequestDto member = new MemberRequestDto("호박", "testAddress",
                "01011112222", "호박@호박.com");

        memberService.register(member);

        LocalDate checkIn = LocalDate.now().plusDays(1);;
        LocalDate checkOut = LocalDate.now().plusDays(2);;

        ReservationRequestDto rrd = new ReservationRequestDto("호박@호박.com", checkIn, checkOut);

//        when
        for (int i = 0; i < threadCount; i++) {
            executorService.submit(() -> {
                try {
                    reservationService.reserve(rrd);
                } catch (Exception e) {
                    System.out.println("실패: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();

//        then
        List<Reservation> reservations = reservationRepository.findAll();

        System.out.println("예약 개수 = " + reservations.size());

        assertThat(reservations.size()).isEqualTo(1); // 핵심
    }
}

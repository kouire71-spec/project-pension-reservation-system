package com.kouire71.pension.api.reservation;

import com.kouire71.pension.api.member.dto.MemberRequestDto;
import com.kouire71.pension.api.member.service.MemberService;
import com.kouire71.pension.api.reservation.domain.Reservation;
import com.kouire71.pension.api.reservation.dto.ReservationRequestDto;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import com.kouire71.pension.api.reservation.service.ReservationService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/*
의존성 주입
 */
@SpringBootTest

/*
스프링은 기본적으로 이미 트랜잭션이 있다면 그대로 사용한다(Propagation.REQUIRED)
그러므로 테스트 케이스 내부 객체의 트랜잭션은 새로 생성되지 않고 테스트 케이스 트랜잭션에 참여하게 된다
트랜잭션이 새로 생성되는 경우 -> 기존 트랜잭션이 없을때 / REQUIRES_NEW
같은 클래스 내부에서 트랜잭션을 호출할 경우 Spring AOP 프록시를 거치지 못하므로 트랜잭션이 무시된다, 즉 트랜잭션은 객체를 통해야 유효하다
 */

/*
em.persist  1차 캐시 반영
em.clear    캐시 삭제
rollback    트랜젝션 취소
em.flush    DB 반영(임시 -> sql 발생, commit하지 않으면 롤백됨)
commit      DB 반영(확정)
 */
@Transactional

/*
런타임 예외 발생시 트랜잭션은 rollback-only인 상태가 된다, 일반 예외의 경우 예외 처리를 기대하므로 commit한다
테스트 케이스 트랜잭션에 롤백을 허용하지 않으면 테스트 종료 직전 반드시 스프링이 commit을 시도한다(당연)
이 경우 테스트 케이스에서 런타임 예외 발생시 트랜잭션이 rollback-only인 상태로 정상 종료(commit)를 시도,
UnexpectedRollbackException이 발생하고 테스트가 실패한다 + jpql도 위험요소
 */
@Rollback(value = true)
public class ReservationServiceTest {

    @Autowired MemberService memberService;
    @Autowired ReservationService reservationService;

    @Test
    void 예약등록_성공() {

        System.out.println("예약등록 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now().plusDays(1);;
        LocalDate checkOutDate = LocalDate.now().plusDays(2);;

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

//        when
        Long reservationId = reservationService.reserve(rrd);

//        then
        Reservation result = reservationService.findById(reservationId);
        Assertions.assertThat(result.getCheckOutDate()).isEqualTo(checkOutDate);
    }

    @Test
    void 예약등록_과거날짜_실패() {

        System.out.println("예약등록 과거날짜 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now().minusDays(1);
        LocalDate checkOutDate = LocalDate.now().plusDays(1);;

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

//        when
//        then
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class,
                () -> reservationService.reserve(rrd));
    }

    @Test
    void 예약등록_당일날짜_실패() {

        System.out.println("예약등록 당일날짜 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now();
        LocalDate checkOutDate = checkInDate.plusDays(1);

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

//        when
//        then
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class,
                () -> reservationService.reserve(rrd));
    }

    @Test
    void 예약등록_역전날짜_실패() {

        System.out.println("예약등록 역전날짜 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now().plusDays(1);;
        LocalDate checkOutDate = checkInDate.minusDays(1);

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

//        when
//        then
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class,
                () -> reservationService.reserve(rrd));
    }

    @Test
    void 예약등록_겹침날짜_실패() {

        System.out.println("예약등록 겹침날짜 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now().plusDays(1);;
        LocalDate checkOutDate = LocalDate.now().plusDays(3);;

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

        LocalDate checkInDate2 = LocalDate.now().plusDays(2);;
        LocalDate checkOutDate2 = LocalDate.now().plusDays(4);;

        ReservationRequestDto rrd2 = new ReservationRequestDto("앵두@앵두.com", checkInDate2, checkOutDate2);

//        when
//        then
        reservationService.reserve(rrd);

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class,
                () -> reservationService.reserve(rrd2));
    }

    @Test
    void 예약등록_경계날짜_성공() {

        System.out.println("예약등록 경계날짜 테스트");
//        given
        MemberRequestDto member = new MemberRequestDto("앵두", "testAddress",
                "01011112222", "앵두@앵두.com");

        memberService.register(member);

        LocalDate checkInDate = LocalDate.now().plusDays(1);;
        LocalDate checkOutDate = LocalDate.now().plusDays(2);;

        ReservationRequestDto rrd = new ReservationRequestDto("앵두@앵두.com", checkInDate, checkOutDate);

        LocalDate checkInDate2 = LocalDate.now().plusDays(2);;
        LocalDate checkOutDate2 = LocalDate.now().plusDays(3);;

        ReservationRequestDto rrd2 = new ReservationRequestDto("앵두@앵두.com", checkInDate2, checkOutDate2);

//        when
        reservationService.reserve(rrd);
        reservationService.reserve(rrd2);

        System.out.println("예약전체조회");
        List<ReservationResponseDto> result = reservationService.findAllDto();

//        then
        assertThat(result.size()).isEqualTo(2);
    }
}

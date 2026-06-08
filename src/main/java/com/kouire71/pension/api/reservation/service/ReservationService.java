package com.kouire71.pension.api.reservation.service;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.service.MemberService;
import com.kouire71.pension.api.reservation.domain.Reservation;
import com.kouire71.pension.api.reservation.dto.ReservationRequestDto;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import com.kouire71.pension.api.reservation.repository.JpaReservationRepository;
import com.kouire71.pension.api.reservation.repository.ReservationLockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final ReservationLockRepository reservationLockRepository;

    private final JpaReservationRepository jpaReservationRepository;

    private final MemberService memberService;

    public Long reserve(ReservationRequestDto rrd) {

        /*
        비관적 락
        반드시 읽기 전에 락을 잡아야 한다 락 이전에 실행된 로직은 보호받지 못하기에
        락이 걸렸다고해도 다른곳에서 이미 검증을 마쳤다면 락대기 후 똑같이 저장에 성공하게된다
         */
        reservationLockRepository.lock();

        Member member = memberService.findByEmail(rrd.getMemberEmail());

//        예약충돌 체크 로직

        LocalDate today = LocalDate.now();

        if(rrd.getCheckInDate().isBefore(today)) {

            throw new IllegalStateException("예약 날짜를 다시 확인해주세요.");
        }

        if(rrd.getCheckInDate().isEqual(today)) {

            throw new IllegalStateException("당일 예약은 불가능 합니다.");
        }

        if(rrd.getCheckOutDate().isEqual(rrd.getCheckInDate()) ||
                rrd.getCheckOutDate().isBefore(rrd.getCheckInDate())) {

            throw new IllegalStateException("체크아웃은 체크인 이후여야 합니다.");
        }

        /*
        메모리 검증 방식(매번 전체를 조회 / n+1 위험)

        List<Reservation> findAll = jpaReservationRepository.findAll();

        for(Reservation findOne : findAll) {

            boolean isOverlap =
                    !(findOne.getCheckOutDate().isBefore(rrd.getCheckInDate()) ||
                            findOne.getCheckInDate().isAfter(rrd.getCheckOutDate()) ||
                            findOne.getCheckOutDate().isEqual(rrd.getCheckInDate()) ||
                            findOne.getCheckInDate().isEqual(rrd.getCheckOutDate()));

            if (isOverlap) {

                throw new IllegalStateException("이미 예약된 날짜입니다.");
            }
        }
         */

        boolean exists = jpaReservationRepository.verification(rrd.getCheckInDate(), rrd.getCheckOutDate());

        if(exists) {
            throw new IllegalStateException("이미 예약된 날짜입니다.");
        }

        Reservation reservation = Reservation.create(member, rrd.getCheckInDate(), rrd.getCheckOutDate());

        jpaReservationRepository.save(reservation);

        return reservation.getId();
    }

    public Reservation findById(Long reservationId) {

        return jpaReservationRepository.findById(reservationId);
    }

    /*
    member_id 1 member_id 2 예약을 각각 두개씩 등록 후 전체 조회 시 select쿼리는 각각 한번씩 나간건
    처음 select로 Member 엔티티를 끌고 왔을때 이미 1차 캐시에 엔티티가 존재했기 때문에 DB조회를 거치지 않고 캐시에서 가져온것
    N+1은 "엔티티 개수" 기준이 아니라 "고유 ID 개수" 기준으로 터진다
    JPA는 같은 PK면 무조건 1차 캐시에서 재사용한다

    public List<ReservationResponseDto> findAll() {

        List<Reservation> reservations = jpaReservationRepository.findAll();

        return reservations.stream().map( reservation -> new ReservationResponseDto(
                reservation.getId(),
                reservation.getMember().getMemberName(),
                reservation.getMember().getEmail(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getStatus()
        )).toList();
    }
     */

    /*
    public List<ReservationResponseDto> findAllWithMember() {

        List<Reservation> reservations = jpaReservationRepository.findAllWithMember();

        return reservations.stream().map( reservation -> new ReservationResponseDto(
                reservation.getId(),
                reservation.getMember().getMemberName(),
                reservation.getMember().getEmail(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getStatus()
        )).toList();
    }
     */

    public List<ReservationResponseDto> findAllDto() {

        return jpaReservationRepository.findAllDto();
    }
}

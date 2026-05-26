package com.kouire71.pension.api.reservation.service;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.service.MemberService;
import com.kouire71.pension.api.reservation.domain.Reservation;
import com.kouire71.pension.api.reservation.dto.ReservationRequestDto;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import com.kouire71.pension.api.reservation.repository.JpaReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final JpaReservationRepository jpaReservationRepository;

    private final MemberService memberService;

    public Long reserve(ReservationRequestDto rrd) {

        Member member = memberService.findByEmail(rrd.getMemberEmail());

//        예약충돌 체크 로직
        LocalDate today = LocalDate.now();

        if(rrd.getCheckInDate().isEqual(today)) {

            throw new IllegalStateException("당일 예약은 불가능 합니다.");
        }

        if(rrd.getCheckOutDate().isEqual(rrd.getCheckInDate()) ||
                rrd.getCheckOutDate().isBefore(rrd.getCheckInDate())) {

            throw new IllegalStateException("체크아웃은 체크인 이후여야 합니다.");
        }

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

        Reservation reservation = Reservation.create(member, rrd.getCheckInDate(), rrd.getCheckOutDate());

        jpaReservationRepository.save(reservation);

        return reservation.getId();
    }

    public Reservation findById(Long reservationId) {

        return jpaReservationRepository.findById(reservationId);
    }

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
}

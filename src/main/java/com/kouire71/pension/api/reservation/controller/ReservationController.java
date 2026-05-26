package com.kouire71.pension.api.reservation.controller;

import com.kouire71.pension.api.reservation.dto.ReservationRequestDto;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import com.kouire71.pension.api.reservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/reservation/new")
    public String reserve(@RequestBody ReservationRequestDto rrd) {

        reservationService.reserve(rrd);

        return "예약 완료!";
    }

    @GetMapping("/reservation")
    public List<ReservationResponseDto> findAll() {

        return reservationService.findAll();
    }
}

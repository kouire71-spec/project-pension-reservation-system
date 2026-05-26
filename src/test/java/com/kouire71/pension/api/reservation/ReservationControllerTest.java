package com.kouire71.pension.api.reservation;

import com.kouire71.pension.api.reservation.controller.ReservationController;
import com.kouire71.pension.api.reservation.domain.ReservationStatus;
import com.kouire71.pension.api.reservation.dto.ReservationResponseDto;
import com.kouire71.pension.api.reservation.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.BDDMockito.given; // BDD 스타일 Mockito 문법
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReservationController.class)
public class ReservationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReservationService reservationService;

    @Test
    void 예약등록_성공() throws Exception {

        System.out.println("예약등록 테스트");
//        given
        String json = """
                        {
                        "memberEmail": "귤@귤.com",
                        "checkInDate": "2026-06-01",
                        "checkOutDate": "2026-06-02"
                        }
                        """;

//        when
//        then
        mockMvc.perform(post("/api/reservation/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void 예약조회_전체_성공() throws Exception {

        System.out.println("예약조회 전체 테스트");
//        given
        given(reservationService.findAll()).willReturn(List.of(
                new ReservationResponseDto(1L, "귤", "귤@귤.com", LocalDate.of(2029,6,1), LocalDate.of(2029,6,2), ReservationStatus.RESERVED),
                new ReservationResponseDto(2L, "귤", "귤@귤.com", LocalDate.of(2029,6,2), LocalDate.of(2026,6,3), ReservationStatus.RESERVED)
        ));

//        when
//        then
        mockMvc.perform(get("/api/reservation"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].checkInDate").value("2029-06-01"));

    }
}

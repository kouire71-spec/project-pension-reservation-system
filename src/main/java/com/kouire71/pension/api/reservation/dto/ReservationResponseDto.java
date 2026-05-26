package com.kouire71.pension.api.reservation.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.reservation.domain.ReservationStatus;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class ReservationResponseDto {

    private Long id;

    //private Member member;    -> DTO에 엔티티 x 연관관계설정 -> json으로 정보를 보내기 위해 무한루프

    private String memberName;

    private String memberEmail;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private ReservationStatus status;

    @JsonCreator
    public ReservationResponseDto(@JsonProperty("id") Long id,
                                  @JsonProperty("memberName") String memberName,
                                  @JsonProperty("memberEmail") String memberEmail,
                                  @JsonProperty("checkInDate") LocalDate checkInDate,
                                  @JsonProperty("checkOutDate") LocalDate checkOutDate,
                                  @JsonProperty("status") ReservationStatus status
    ) {
        this.id = id;
        this.memberName = memberName;
        this.memberEmail = memberEmail;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
    }
}

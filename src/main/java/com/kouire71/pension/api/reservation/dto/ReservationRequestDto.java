package com.kouire71.pension.api.reservation.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class ReservationRequestDto {

//    dto를 따로 작성하는 이유 api스펙(계층분리), 검증 가능, Lazy, 무한루프, 보안문제 등

    /*
        기본적으로 Jackson 내부동작에서 기본 생성자를 통해 객체를 만들고 리플렉션을 통해 필드에 값을 주입한다
        기본, setter 방식은 필드 값이 변경될 위험이 존재
        직접 Jackson 생성자를 만드는 방식은 필드를 final로 만들어 완전한 불변 객체로 만들 수 있다
        @AllArgsConstructor만으로도 동작하는데 필드와 파라미터명이 동일하고 Springboot에서 컴파일 옵션을 제공해주며
        Jackson 버전이 호환되기 때문이다 여러 조건이 붙기에 안정적이지 못하다
     */

    private final String memberEmail;

    private final LocalDate checkInDate;

    private final LocalDate checkOutDate;

    @JsonCreator
    public ReservationRequestDto(
            @JsonProperty("memberEmail") String memberEmail,
            @JsonProperty("checkInDate") LocalDate checkInDate,
            @JsonProperty("checkOutDate") LocalDate checkOutDate
    ) {
        this.memberEmail = memberEmail;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }
}

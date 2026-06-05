package com.kouire71.pension.api.reservation.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class ReservationRequestDto {

    /*
    dto를 따로 작성하는 이유 api스펙(계층분리), 검증 가능, Lazy, 무한루프, 보안문제 등
     */

    private final String memberEmail;

    private final LocalDate checkInDate;

    private final LocalDate checkOutDate;

    /*
    Jackson 객체 바인딩 우선 순위 -> 생성자 기반 / setter 기반 / 필드 직접 접근

    Jackson 설정에서 field 접근이 허용된 경우(fieldVisibility) 기본 생성자를 통해 객체를 만들고
    리플렉션을 통해 필드에 직접 접근해 값을 주입할 수 있다

    기본생성자 + 필드 직접 접근 방식은 캡슐화가 깨지는 문제를 가지고
    기본생성자 + setter 방식은 객체 생성 이후에도 내부 필드 값이 변경될 위험이 존재
    생성자 기반 바인딩은 필드를 final로 선언하여 불변 객체를 만들 수 있고 객체 생성 시점에 모든 값이 주입되어 안정성이 높다

    @AllArgsConstructor를 활용한 바인딩도 가능하지만 필드와 파라미터명이 일치해야하고 컴파일 옵션(-parameters),
    Jackson 설정 등 여러 조건에 의존하기 때문에 불안정
     */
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

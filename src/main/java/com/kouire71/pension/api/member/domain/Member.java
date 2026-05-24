package com.kouire71.pension.api.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String memberName;

    private String address;

    private String phoneNumber;

    private String email;

    public static Member create(String memberName, String address, String phoneNumber, String email) {
        Member member = new Member();
        member.memberName = memberName;
        member.address = address;
        member.phoneNumber = phoneNumber;
        member.email = email;

        return member;
    }
}

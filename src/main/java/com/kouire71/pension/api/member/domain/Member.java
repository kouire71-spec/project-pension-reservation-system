package com.kouire71.pension.api.member.domain;

import com.kouire71.pension.api.reservation.domain.Reservation;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Long id;

    @OneToMany(mappedBy = "member")
    private List<Reservation> reservations = new ArrayList<>();

    private String memberName;

    private String address;

    private String phoneNumber;

    private String email;

//    생성 메서드
    public static Member create(String memberName, String address, String phoneNumber, String email) {
        Member member = new Member();
        member.memberName = memberName;
        member.address = address;
        member.phoneNumber = phoneNumber;
        member.email = email;

        return member;
    }

//    MemoryMemberRepository sequence
    public void setMemoryMemberId(Long id) {
        this.id = id;
    }
}

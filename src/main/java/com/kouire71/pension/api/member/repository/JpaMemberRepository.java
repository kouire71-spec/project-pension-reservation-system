package com.kouire71.pension.api.member.repository;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.reservation.repository.JpaReservationRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Primary
@Repository
@RequiredArgsConstructor
public class JpaMemberRepository implements MemberRepository {

    private final EntityManager em;

    public void save(Member member) {

        em.persist(member);
    }

    public Member findById(Long memberId) {

        return em.find(Member.class, memberId);
    }

    public Member findByEmail(String memberEmail) {

        return em.createQuery("select m from Member m where m.email = :memberEmail", Member.class)
                .setParameter("memberEmail", memberEmail)
                .getSingleResult();
    }

    public List<Member> findAll() {

        return em.createQuery("select m from Member m", Member.class)
                .getResultList();
    }
}

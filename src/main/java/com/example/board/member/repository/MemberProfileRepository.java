package com.example.board.member.repository;

import com.example.board.member.entity.MemberProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberProfileRepository extends JpaRepository<MemberProfile, Long> {
    boolean existsByNickname(String nickname);
}

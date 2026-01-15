package com.example.board.member.service.impl;

import com.example.board.member.dto.command.MemberProfileCreateCommand;
import com.example.board.member.entity.MemberProfile;
import com.example.board.member.repository.MemberProfileRepository;
import com.example.board.member.service.MemberProfileTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberProfileTransactionServiceImpl implements MemberProfileTransactionService {
    private final MemberProfileRepository memberProfileRepository;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void insert(Long id, MemberProfileCreateCommand command) {
        var profile = MemberProfile.create(id, command.nickname());
        memberProfileRepository.save(profile);
    }
}

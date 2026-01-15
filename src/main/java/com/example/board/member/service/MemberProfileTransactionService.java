package com.example.board.member.service;

import com.example.board.member.dto.command.MemberProfileCreateCommand;

public interface MemberProfileTransactionService {
    void insert(Long id, MemberProfileCreateCommand command);
}

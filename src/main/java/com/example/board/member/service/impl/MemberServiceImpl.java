package com.example.board.member.service.impl;

import com.example.board.member.dto.command.MemberNicknameUpdateCommand;
import com.example.board.member.dto.command.MemberProfileCreateCommand;
import com.example.board.member.dto.response.MemberProfileResponse;
import com.example.board.member.dto.response.MemberProfileResult;
import com.example.board.member.exception.UnHandleDataIntegrityViolationException;
import com.example.board.member.repository.MemberProfileRepository;
import com.example.board.member.service.MemberProfileTransactionService;
import com.example.board.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private static final String MEMBER_PROFILE_PK_CONSTRAINT_NAME = "PRIMARY";
    private static final String MEMBER_PROFILE_NICKNAME_CONSTRAINT_NAME = "uk_member_profile_nickname";
    private final MemberProfileRepository memberProfileRepository;
    private final MemberProfileTransactionService memberProfileTransactionService;

    @Override
    public MemberProfileResult.CreateProfile createProfile(Long id, MemberProfileCreateCommand command) {
        try {
            memberProfileTransactionService.insert(id, command);
            log.info("회원 프로필 생성 성공: {}", id);
            return new MemberProfileResult.CreateProfile.Success();
        } catch (DataIntegrityViolationException e) {
            String constraintName = findConstraintName(e);
            if(MEMBER_PROFILE_PK_CONSTRAINT_NAME.equals(constraintName)) {
                return new MemberProfileResult.CreateProfile.AlreadyExists();
            }
            if(MEMBER_PROFILE_NICKNAME_CONSTRAINT_NAME.equals(constraintName)) {
                return new MemberProfileResult.CreateProfile.NicknameDuplicate();
            }
            throw new UnHandleDataIntegrityViolationException(e);
        }
    }

    @Override
    public MemberProfileResult.GetProfile getProfile(Long id) {
        return memberProfileRepository.findById(id)
                .<MemberProfileResult.GetProfile>map(profile -> new MemberProfileResult.GetProfile.Found(new MemberProfileResponse(profile.getNickname().strip(), profile.getCreatedAt())))
                .orElseGet(MemberProfileResult.GetProfile.NotFound::new);
    }

    @Override
    public MemberProfileResult.UpdateNickname updateNickname(Long id, MemberNicknameUpdateCommand command) {
        return null;
    }

    @Override
    @Transactional
    public MemberProfileResult.DeleteProfile deleteProfile(Long id) {
        memberProfileRepository.deleteById(id);
        log.info("회원 프로필 삭제: {}", id);
        return new MemberProfileResult.DeleteProfile.Success();
    }

    @Override
    public MemberProfileResult.VerifyNickname isNicknameAvailable(String nickname) {
        if (!memberProfileRepository.existsByNickname(nickname)) {
            return new MemberProfileResult.VerifyNickname.Available("사용 가능한 닉네임입니다.");
        }
        return new MemberProfileResult.VerifyNickname.Used("이미 사용 중인 닉네임입니다.");
    }

    private String findConstraintName(Throwable throwable) {
        for(var cause = throwable.getCause(); cause != null; cause = cause.getCause()) {
            if(cause instanceof ConstraintViolationException cve) {
                return cve.getConstraintName();
            }
        }
        return null;
    }
}

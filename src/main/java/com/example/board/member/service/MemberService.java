package com.example.board.member.service;

import com.example.board.member.dto.command.MemberNicknameUpdateCommand;
import com.example.board.member.dto.command.MemberProfileCreateCommand;
import com.example.board.member.dto.response.MemberProfileResult;

public interface MemberService {
    // 회원 정보 생성 메서드
    MemberProfileResult.CreateProfile createProfile(Long id, MemberProfileCreateCommand command);
    // 회원 정보 조회 메서드
    MemberProfileResult.GetProfile getProfile(Long id);
    // 닉네임 수정 메서드(본인만 가능)
    MemberProfileResult.UpdateNickname updateNickname(Long id, MemberNicknameUpdateCommand command);
    // 회원 프로필 삭제 메서드
    MemberProfileResult.DeleteProfile deleteProfile(Long id);
    // 닉네임 사용 가능 확인 메서드
    MemberProfileResult.VerifyNickname isNicknameAvailable(String nickname);
}

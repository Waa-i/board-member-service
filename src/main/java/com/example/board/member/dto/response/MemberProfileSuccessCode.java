package com.example.board.member.dto.response;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum MemberProfileSuccessCode implements ApiCode {
    PROFILE_CREATED("MEMBER_PROFILE_S_001", "회원 프로필 생성", HttpStatus.CREATED),
    PROFILE_FOUND("MEMBER_PROFILE_S_002", "회원 프로필 조회", HttpStatus.OK),
    PROFILES_FOUND("MEMBER_PROFILE_S_003", "회원 프로필 목록 조회", HttpStatus.OK),
    NICKNAME_UPDATED("MEMBER_PROFILE_S_004", "회원 닉네임 변경", HttpStatus.OK),
    PROFILE_DELETED("MEMBER_PROFILE_S_005", "회원 프로필 삭제", HttpStatus.OK),
    NICKNAME_VERIFIED("MEMBER_PROFILE_S_006", "회원 닉네임 사용 가능 여부 확인", HttpStatus.OK)
    ;

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    MemberProfileSuccessCode(String code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}

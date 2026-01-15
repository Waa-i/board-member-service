package com.example.board.member.dto.response;

public sealed interface MemberProfileResult {
    sealed interface CreateProfile extends MemberProfileResult {
        record Success() implements CreateProfile {}
        record AlreadyExists() implements CreateProfile {}
        record NicknameDuplicate() implements CreateProfile {}
    }

    sealed interface GetProfile extends MemberProfileResult {
        record Found(MemberProfileResponse response) implements GetProfile {}
        record NotFound() implements GetProfile {}
    }

    sealed interface UpdateNickname extends MemberProfileResult {
        record Success() implements UpdateNickname {}
        record NotFound() implements UpdateNickname {}
        record NicknameDuplicate() implements UpdateNickname {}
    }

    sealed interface DeleteProfile extends MemberProfileResult {
        record Success() implements DeleteProfile {}
    }
    // 나중에 정책 추가 가능 (ex: 금칙어)
    sealed interface VerifyNickname extends MemberProfileResult {
        record Available(String message) implements VerifyNickname {}
        record Used(String message) implements VerifyNickname {}
    }
}

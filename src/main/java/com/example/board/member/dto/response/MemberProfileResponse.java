package com.example.board.member.dto.response;

import java.time.LocalDateTime;

public record MemberProfileResponse(String nickname, LocalDateTime signedUpAt) {
}

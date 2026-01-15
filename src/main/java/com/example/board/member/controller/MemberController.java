package com.example.board.member.controller;

import com.example.board.member.dto.command.MemberProfileCreateCommand;
import com.example.board.member.dto.request.MemberProfileCreateRequest;
import com.example.board.member.dto.response.*;
import com.example.board.member.service.MemberService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.example.board.member.dto.response.MemberProfileResult.*;

@Validated
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PutMapping("/{member-id}/profile")
    public ResponseEntity<ApiResponse<Void>> createProfile(@Min(1) @PathVariable("member-id") Long id, @RequestBody MemberProfileCreateRequest request) {
        var result = memberService.createProfile(id, new MemberProfileCreateCommand(request.nickname()));

        return switch (result) {
            case CreateProfile.AlreadyExists _ -> {
                var code = MemberProfileSuccessCode.PROFILE_FOUND;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code));
            }
            case CreateProfile.NicknameDuplicate _ -> {
                var code = MemberProfileErrorCode.NICKNAME_DUPLICATED;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.error(code));
            }
            case CreateProfile.Success _ -> {
                var code = MemberProfileSuccessCode.PROFILE_CREATED;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code));
            }
        };
    }

    @GetMapping("/availability")
    public ResponseEntity<ApiResponse<AvailabilityData>> checkNicknameAvailability(
            @NotBlank(message = "닉네임을 입력해주세요.")
            @Size(min = 2, max = 20, message = "닉네임은 2~20자입니다.")
            @Pattern(
                    regexp = "^[a-z0-9가-힣]+$",
                    message = "닉네임은 한글, 영문 소문자, 숫자만 사용할 수 있습니다."
            )
            @RequestParam
            String nickname) {

        var result = memberService.isNicknameAvailable(nickname);
        var code = MemberProfileSuccessCode.NICKNAME_VERIFIED;

        return switch (result) {
            case VerifyNickname.Available(var message) ->
                ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code, AvailabilityData.ok(message)));
            case VerifyNickname.Used(var message) ->
                ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code, AvailabilityData.no(message)));
        };
    }

    @GetMapping("/{member-id}")
    public ResponseEntity<ApiResponse<MemberProfileResponse>> getProfile(@PathVariable("member-id") Long id) {
        var result = memberService.getProfile(id);

        return switch (result) {
            case GetProfile.NotFound _ -> {
                var code = MemberProfileErrorCode.PROFILE_NOT_FOUND;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.error(code));
            }
            case GetProfile.Found(var response) -> {
                var code = MemberProfileSuccessCode.PROFILE_FOUND;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code, response));
            }
        };
    }

    @DeleteMapping("/{member-id}")
    public ResponseEntity<ApiResponse<Void>> deleteProfile(@PathVariable("member-id") Long id) {
        var result = memberService.deleteProfile(id);

        return switch (result) {
            case DeleteProfile.Success _ -> {
                var code = MemberProfileSuccessCode.PROFILE_DELETED;
                yield ResponseEntity.status(code.getHttpStatus())
                        .body(ApiResponse.success(code));
            }
        };
    }
}

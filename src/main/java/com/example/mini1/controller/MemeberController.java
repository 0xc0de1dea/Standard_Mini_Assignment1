package com.example.mini1.controller;

import com.example.mini1.dto.MemberDto;
import com.example.mini1.exception.CustomException;
import com.example.mini1.type.ErrorCode;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MemeberController {
    private final List<MemberDto> memberDtoList = new ArrayList<>();

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@Valid @RequestBody MemberDto memberDto) {
        if (memberDtoList.size() >= 10){
            throw new CustomException(ErrorCode.LIMIT_EXCEEDED_USER);
        }

        memberDtoList.add(memberDto);

        return ResponseEntity.ok("회원가입이 완료되었습니다.");
    }

    @GetMapping("/check")
    public ResponseEntity<?> check(@RequestParam String name) {
        if (name == null || name.length() < 2){
            throw new CustomException(ErrorCode.INVALID_NAME);
        }

        boolean isExist = false;

        for (MemberDto memberDto : memberDtoList) {
            if (memberDto.getName().equals(name)){
                isExist = true;
                break;
            }
        }

        if (isExist){
            throw new CustomException(ErrorCode.DUPLICATE_NAME);
        }

        return ResponseEntity.ok("사용 가능한 이름입니다.");
    }
}

package com.miniproject.userservice.controller;

import com.miniproject.userservice.dto.MemberResponse;
import com.miniproject.userservice.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    // Inject MemberService menggunakan Spring IoC
    private final MemberService memberService;

    @GetMapping("/active-this-year")
    public ResponseEntity<List<MemberResponse>> getActiveMembersThisYear() {
        List<MemberResponse> response = memberService.getProcessedActiveMembers();
        return ResponseEntity.ok(response);
    }
}
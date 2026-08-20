package com.miniproject.userservice.service;

import com.miniproject.userservice.dto.MemberResponse;
import com.miniproject.userservice.entity.Member;
import com.miniproject.userservice.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemberService {

    // Implementasi Spring IoC (Constructor Injection via Lombok)
    private final MemberRepository memberRepository;

    public List<MemberResponse> getProcessedActiveMembers() {
        // 1. Ambil data dari database menggunakan Native Query
        List<Member> rawMembers = memberRepository.findActiveMembersThisYear();

        // 2. Demonstrasi Java Stream API untuk manipulasi data
        return rawMembers.stream()
                .map(member -> {
                    MemberResponse response = new MemberResponse();
                    // Mengubah nama menjadi huruf kapital semua sebagai contoh manipulasi
                    response.setFullName(member.getName().toUpperCase()); 
                    response.setContactEmail(member.getEmail());
                    response.setMembershipStatus(member.getIsActive() ? "ACTIVE" : "INACTIVE");
                    return response;
                })
                .collect(Collectors.toList());
    }
}
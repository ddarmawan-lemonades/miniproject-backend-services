package com.miniproject.userservice.repository;

import com.miniproject.userservice.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    
    // Demonstrasi Intermediate Native SQL Query
    // Mengambil member aktif yang mendaftar di tahun berjalan
    @Query(value = "SELECT * FROM members WHERE is_active = true AND EXTRACT(YEAR FROM registration_date) = EXTRACT(YEAR FROM CURRENT_DATE) ORDER BY registration_date DESC", nativeQuery = true)
    List<Member> findActiveMembersThisYear();
}
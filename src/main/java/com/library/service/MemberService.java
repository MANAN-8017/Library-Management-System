package com.library.service;

import com.library.dto.RegisterRequest;
import com.library.entity.Member;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER - CREATE
    public Member registerMember(RegisterRequest request) {
        Member member = new Member();
        member.setName(request.getName());
        member.setEmail(request.getEmail());
        member.setPassword(passwordEncoder.encode(request.getPassword()));  // BCrypt encode
        member.setRole(request.getRole() != null ? request.getRole() : "ROLE_MEMBER");
        return memberRepository.save(member);
    }

    // READ ALL - ADMIN
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // READ ONE
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    // UPDATE
    public Member updateMember(Long id, Member updatedMember) {
        Member existing = getMemberById(id);
        existing.setName(updatedMember.getName());
        existing.setEmail(updatedMember.getEmail());
        return memberRepository.save(existing);
    }

    // DELETE - ADMIN
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }
}

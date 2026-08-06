package com.halo.shop.member;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;

@Service
public class MemberService {
    private final MemberRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public MemberService(MemberRepository repository) { this.repository = repository; }

    @Transactional
    public MemberResponse signup(SignupRequest request) {
        String email = request.email.trim().toLowerCase(Locale.ROOT);
        if (repository.existsByEmailIgnoreCase(email)) throw new IllegalArgumentException("이미 가입된 이메일입니다.");
        Member member = repository.save(new Member(request.name.trim(), email, passwordEncoder.encode(request.password)));
        return new MemberResponse(member);
    }
}

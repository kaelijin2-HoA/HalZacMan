package com.halo.shop.member;

import java.time.LocalDateTime;

public class MemberResponse {
    public final Long id;
    public final String name;
    public final String email;
    public final LocalDateTime createdAt;
    public MemberResponse(Member member) {
        this.id = member.getId(); this.name = member.getName();
        this.email = member.getEmail(); this.createdAt = member.getCreatedAt();
    }
}

package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MemberServiceImpl implements MemberService {

    private static final List<Member> members = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong(1);

    @Override
    public Member addMember(Member member) {
        member.setMemberId(counter.getAndIncrement());
        members.add(member);
        return member;
    }

    @Override
    public List<Member> getAllMembers() {
        return members;
    }

    @Override
    public Optional<Member> getMemberById(Long id) {
        return members.stream()
                .filter(m -> m.getMemberId().equals(id))
                .findFirst();
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = getMemberById(id).get();
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        existing.setEmail(member.getEmail());
        return existing;
    }

    @Override
    public List<Member> getMembersByPhone(String phone) {
        List<Member> result = new ArrayList<>();
        for (Member m : members) {
            if (m.getPhone().equals(phone)) {
                result.add(m);
            }
        }
        return result;
    }

    // ✅ Day 12
    @Override
    public List<Member> getMemberByEmail(String email) {
        List<Member> result = new ArrayList<>();
        for (Member m : members) {
            if (m.getEmail().equalsIgnoreCase(email)) {
                result.add(m);
            }
        }
        return result;
    }
}

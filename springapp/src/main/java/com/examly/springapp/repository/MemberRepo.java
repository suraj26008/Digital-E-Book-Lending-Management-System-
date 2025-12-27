package com.examly.springapp.repository;

import com.examly.springapp.model.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MemberRepo {

    private static final List<Member> members = new ArrayList<>();

    public Member save(Member member) {
        members.add(member);
        return member;
    }

    public List<Member> findAll() {
        return members;
    }
}

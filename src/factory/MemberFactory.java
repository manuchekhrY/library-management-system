package factory;

import model.Member;

public class MemberFactory {

    private int nextMemberId = 1;

    public Member createMember(String name, String email) {

        Member member = new Member(nextMemberId, name, email);

        nextMemberId++;

        return member;
    }

}

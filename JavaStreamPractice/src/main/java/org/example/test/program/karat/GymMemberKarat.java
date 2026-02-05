package org.example.test.program.karat;



import java.util.*;
//import org.junit.Test;
//import static org.junit.Assert.*;

/*
We are building a program to manage a gym's membership.
*/

enum MembershipStatus {
    BRONZE,
    SILVER,
    GOLD
}

/* Data about a gym member */
class Member {
    public int memberId;
    public String name;
    public MembershipStatus membershipStatus;

    public Member(int memberId, String name, MembershipStatus membershipStatus) {
        this.memberId = memberId;
        this.name = name;
        this.membershipStatus = membershipStatus;
    }

    @Override
    public String toString() {
        return "Member ID: " + memberId +
                ", Name: " + name +
                ", Membership Status: " + membershipStatus;
    }
}

/* Data for managing a gym membership */
class Membership {
    public List<Member> members;

    public Membership() {
        members = new ArrayList<>();
    }

    public void addMember(Member member) {
        if(member.membershipStatus==null){
            member.membershipStatus = MembershipStatus.BRONZE;
        }
        members.add(member);
    }

    public void updateMembership(int memberId, MembershipStatus membershipStatus) {
        for (Member member : members) {
            if (member.memberId == memberId) {
                member.membershipStatus = membershipStatus;
                break;
            }
        }
    }

    public MembershipStatistics getMembershipStatistics() {
        int totalMembers = members.size();
        int totalPaidMembers = 0;

        for (Member member : members) {
            if (member.membershipStatus == MembershipStatus.GOLD || member.membershipStatus == MembershipStatus.SILVER) {
                totalPaidMembers++;
            }
        }

        double conversionRate =
                (totalPaidMembers / (double) totalMembers) * 100.0;

        return new MembershipStatistics(
                totalMembers,
                totalPaidMembers,
                conversionRate
        );
    }
}

/* Class for returning membership statistics */
class MembershipStatistics {
    public int totalMembers;
    public int totalPaidMembers;
    public double conversionRate;

    public MembershipStatistics(int totalMembers,
                                int totalPaidMembers,
                                double conversionRate) {
        this.totalMembers = totalMembers;
        this.totalPaidMembers = totalPaidMembers;
        this.conversionRate = conversionRate;
    }
}

/* Test / Runner class */
class Solution {

    public static void main(String[] args) {
        testMember();
        testMembership();
        System.out.println("All tests passed ✅");
    }

    public static void testMember() {
        System.out.println("Running testMember");

        Member testMember =
                new Member(1, "John Doe", MembershipStatus.BRONZE);

        assert testMember.memberId == 1 :
                "member ID should be 1, was " + testMember.memberId;

        assert testMember.name.equals("John Doe") :
                "member name should be John Doe";

        assert testMember.membershipStatus == MembershipStatus.BRONZE :
                "membership status should be BRONZE";
    }

    public static void testMembership() {
        System.out.println("Running testMembership");

        Membership testMembership = new Membership();

        Member testMember =
                new Member(1, "John Doe", MembershipStatus.BRONZE);
        testMembership.addMember(testMember);

        assert testMembership.members.size() == 1 :
                "members size should be 1";

        assert testMembership.members.get(0).equals(testMember) :
                "first member should equal testMember";

        testMembership.updateMembership(1, MembershipStatus.SILVER);

        assert testMembership.members.get(0).membershipStatus
                == MembershipStatus.SILVER :
                "membership status should be SILVER";

        Member testMember2 =
                new Member(2, "Alex C", MembershipStatus.BRONZE);
        testMembership.addMember(testMember2);

        Member testMember3 =
                new Member(3, "Marie C", MembershipStatus.GOLD);
        testMembership.addMember(testMember3);

        Member testMember4 =
                new Member(4, "Joe D", MembershipStatus.SILVER);
        testMembership.addMember(testMember4);

        Member testMember5 =
                new Member(5, "June R", MembershipStatus.BRONZE);
        testMembership.addMember(testMember5);

        MembershipStatistics stats =
                testMembership.getMembershipStatistics();

        assert stats.totalMembers == 5 :
                "total members should be 5";

        assert stats.totalPaidMembers == 3 :
                "total paid members should be 3";

        assert Math.abs(stats.conversionRate - 60.0) < 0.1 :
                "conversion rate should be 60.0";
    }
}
public class team_member {
    private String name;
    private String memberID;

    public team_member(String memberId, String name) {
        this.memberID = memberId;
        this.name = name;
    }

    public String getMemberId() {
        return memberID;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "TeamMember [ID: " + memberID + ", Name: " + name + "]";
    }
}


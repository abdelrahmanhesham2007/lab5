public class Member {
    private final String memberId;
    private final String name;
    private final String contactDetails;
    private boolean active;
    public Member(String memberId, String name, String contactDetails, boolean active) {
        this.memberId = memberId; this.name = name; this.contactDetails = contactDetails; this.active = active;
    }
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getContactDetails() { return contactDetails; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}

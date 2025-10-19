package com.example.reg.model;

public class User {
    private final String username;
    private final String passwordHash;
    private final String studentId;
    private final String fullName;
    private final java.util.LinkedHashSet<String> enrolledCodes = new java.util.LinkedHashSet<>();

    public User(String username, String passwordHash, String studentId, String fullName) {
        this.username = username; this.passwordHash = passwordHash;
        this.studentId = studentId; this.fullName = fullName;
    }
    public String getUsername(){ return username; }
    public String getPasswordHash(){ return passwordHash; }
    public String getStudentId(){ return studentId; }
    public String getFullName(){ return fullName; }
    public java.util.Set<String> getEnrolledCodes() {
    return java.util.Collections.unmodifiableSet(enrolledCodes);
}
    public void setEnrolledCodes(java.util.Collection<String> codes) {
    enrolledCodes.clear();
    enrolledCodes.addAll(codes);
}
    public void enroll(String courseCode)   { enrolledCodes.add(courseCode); }
    public void drop(String courseCode)     { enrolledCodes.remove(courseCode); }

}

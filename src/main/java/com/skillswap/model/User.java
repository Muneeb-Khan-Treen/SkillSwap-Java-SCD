package com.skillswap.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String passwordHash;
    private String bio;
    private String languages;          // comma-separated, e.g. "English,Urdu"

    public User(int id, String name, String email, String passwordHash, String bio, String languages) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.bio = bio;
        this.languages = languages;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getLanguages() { return languages; }
    public void setLanguages(String languages) { this.languages = languages; }
}
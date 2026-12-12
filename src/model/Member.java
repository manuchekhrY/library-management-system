package model;

import util.Validator;

public class Member {

    private final int id;
    private String name;
    private String email;

    public Member(int id, String name, String email) {

        Validator.requireNotBlank(name, "Name");
        Validator.requireNotBlank(email, "Email");
        Validator.requirePositive(id, "ID");

        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + name + ", email=" + email + "]";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        Validator.requireNotBlank(name, "Name");
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        Validator.requireNotBlank(email, "Email");
        this.email = email;
    }
}

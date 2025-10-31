package com.example.demoLesson_Avtivity1.Model;

import jakarta.persistence.*;

@Entity
@Table(name="user")
public class user {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;

    private String name;
    private String email;

    // Getters and Setters
    public user()
    {

    }

    public user(String name, String email)
    {
        this.name=name;
        this.email=email;
    }

    public Long  getid()
    {
        return id;
    }

    public void setid(Long id)
    {
        this.id=id;
    }

    public String  getname()
    {
        return name;
    }

    public void setname(String name)
    {
        this.name=name;
    }

    public String getemail()
    {
        return email;
    }

    public void setemail(String email)
    {
        this.email=email;
    }
}

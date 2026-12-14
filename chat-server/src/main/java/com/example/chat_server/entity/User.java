package com.example.chat_server.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // ユーザーが所属するグループ一覧
    @JsonIgnore
    @ManyToMany(mappedBy = "users")
    private Set<ChatGroup> groups = new HashSet<>();

    public User() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ユーザーが所属するグループ一覧を取得
    public Set<ChatGroup> getGroups() {
        return groups;
    }

    // ユーザーが所属するグループ一覧を設定
    public void setGroups(Set<ChatGroup> groups) {
        this.groups = groups;
    }
}
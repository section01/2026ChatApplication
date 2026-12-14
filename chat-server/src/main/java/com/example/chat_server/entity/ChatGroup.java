package com.example.chat_server.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

// グループ情報を管理するEntity
@Entity
public class ChatGroup {

    // グループID（自動採番）
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // グループ名
    private String name;

    // グループに所属するユーザー一覧
    @ManyToMany
    @JoinTable(
        name = "group_members",
        joinColumns = @JoinColumn(name = "group_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> users = new HashSet<>();

    // 空のコンストラクタ
    public ChatGroup() {
    }

    // グループ名を指定するコンストラクタ
    public ChatGroup(String name) {
        this.name = name;
    }

    // グループIDを取得
    public Long getId() {
        return id;
    }

    // グループ名を取得
    public String getName() {
        return name;
    }

    // グループ名を設定
    public void setName(String name) {
        this.name = name;
    }

    // グループに所属するユーザー一覧を取得
    public Set<User> getUsers() {
        return users;
    }

    // グループに所属するユーザー一覧を設定
    public void setUsers(Set<User> users) {
        this.users = users;
    }
}